package asset.data.explorer.service;

import asset.data.explorer.db.entity.BondEntity;
import asset.data.explorer.db.entity.RatingEntity;
import asset.data.explorer.db.repository.BondRepo;
import asset.data.explorer.mapper.BondMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.javers.core.Javers;
import org.javers.core.JaversBuilder;
import org.javers.core.diff.Diff;
import org.javers.core.diff.changetype.ValueChange;
import org.springframework.stereotype.Service;
import ru.tinkoff.piapi.contract.v1.Bond;
import ru.tinkoff.piapi.contract.v1.Rating;

import java.util.*;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

@Service
@RequiredArgsConstructor
@Slf4j
public class AssetService {

    private final BondRepo bondAssetRepo;
    private final BondMapper bondMapper;

    private final Javers javers = JaversBuilder.javers().build();

    @Transactional
    public void loadBonds(List<Bond> bonds) {
        var ids = bonds.stream().map(Bond::getUid).toList();

        var bondMap = bondAssetRepo.getBondsWithRatingById(ids)
                .stream()
                .collect(toMap(BondEntity::getUid, identity()));

        var bondList = new ArrayList<BondEntity>();
        bonds.forEach(bond -> {
            var newEntity = bondMapper.bondEntityFromBondDto(bond);
            var existEntity = bondMap.get(newEntity.getUid());

            if (existEntity == null) {
                // save new
                log.info("Save bond {}, name {}", bond.getUid(), bond.getName());
                bondList.add(newEntity);

                handleRatings(bond.getRatingsList(), newEntity);
            } else if (existEntity.hasDiff(newEntity)) {
                // find diffs
                Diff diff = javers.compare(existEntity, newEntity);
                List<ValueChange> changes = diff.getChangesByType(ValueChange.class);

                for (var change : changes) {
                    log.info("Update bond {}, name {} with change of {} old value {} -> new value {}",
                            existEntity.getUid(), existEntity.getName(), change.getPropertyNameWithPath(),
                            change.getLeft(), change.getRight());
                }

                // update existed
                bondMapper.updateBond(newEntity, existEntity);
                bondList.add(existEntity);

                handleRatings(bond.getRatingsList(), existEntity);
            } else {
                log.info("No change for bond {}, name {}", bond.getUid(), bond.getName());
                handleRatings(bond.getRatingsList(), existEntity);
            }
        });

        bondAssetRepo.saveAllAndFlush(bondList);
    }

    private void handleRatings(List<Rating> ratingList, BondEntity bondEntity) {
        var newEntityRatings = ratingList.stream().map(bondMapper::bondRatingEntityFromDto).toList();
        var newMap = getAgencyMap(newEntityRatings);
        var savedMap = getAgencyMap(bondEntity.getRatings());

        Set<String> newAgencySet = newMap.keySet();
        Set<String> savedAgencySet = savedMap.keySet();

        var updateAgency = new HashSet<>(newAgencySet);
        updateAgency.retainAll(savedAgencySet);
        bondEntity.getRatings()
                .stream()
                .filter(entity -> updateAgency.contains(entity.getAgencyName()))
                .forEach(entity -> {
                    var newEntity = newMap.get(entity.getAgencyName());
                    bondMapper.updateRating(newEntity, entity);

                    log.info("Agency {}: update rating for {} from {} to {}", entity.getAgencyName(),
                            bondEntity.getName(), entity.getRatingLevel(), newEntity.getRatingLevel());
                });


        var insertAgency = new HashSet<>(newAgencySet);
        insertAgency.removeAll(savedAgencySet);
        insertAgency.stream().map(newMap::get)
                .forEach(entity -> {
                    entity.setBond(bondEntity);
                    bondEntity.getRatings().add(entity);

                    log.info("Agency {}: add rating {} for bond {}", entity.getAgencyName(), entity.getRatingLevel(),
                            bondEntity.getName());
                });


        var removeAgency = new HashSet<>(savedAgencySet);
        removeAgency.removeAll(newAgencySet);
        removeAgency.stream().map(savedMap::get)
                .forEach(entity -> {
                    bondEntity.getRatings().remove(entity);

                    log.info("Agency {}: remove rating {} for bond {}", entity.getAgencyName(), entity.getRatingLevel(),
                            bondEntity.getName());
                });
    }

    private Map<String, RatingEntity> getAgencyMap(Collection<RatingEntity> ratings) {
        Map<String, RatingEntity> entityMap = new HashMap<>();

        for (var rating : ratings) {
            if (entityMap.containsKey(rating.getAgencyName())) {
                var ratingFromMap = entityMap.get(rating.getAgencyName());
                if (rating.getRatingDate().isAfter(ratingFromMap.getRatingDate())) {
                    entityMap.put(rating.getAgencyName(), rating);
                }
            } else {
                entityMap.put(rating.getAgencyName(), rating);
            }
        }

        return entityMap;
    }

}

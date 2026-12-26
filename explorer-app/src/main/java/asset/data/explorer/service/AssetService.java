package asset.data.explorer.service;

import asset.data.explorer.db.entity.BondEntity;
import asset.data.explorer.db.repository.BondAssetRepo;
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

import java.util.ArrayList;
import java.util.List;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

@Service
@RequiredArgsConstructor
@Slf4j
public class AssetService {

    private final BondAssetRepo bondAssetRepo;
    private final BondMapper bondMapper;

    private final Javers javers = JaversBuilder.javers().build();

    @Transactional
    public void loadBonds(List<Bond> bonds) {
        var ids = bonds.stream().map(Bond::getUid).toList();

        var entityMap = bondAssetRepo.findAllById(ids)
                .stream()
                .collect(toMap(
                        BondEntity::getUid,
                        identity()
                ));

        var bondList = new ArrayList<BondEntity>();
        bonds.forEach(bond -> {
            var newEntity = bondMapper.bondEntityFromBondDto(bond);
            var existEntity = entityMap.get(newEntity.getUid());

            if (existEntity == null) {
                // save new
                log.info("Save bond {}, name {}", bond.getUid(), bond.getName());
                bondList.add(newEntity);
            } else if (!existEntity.equals(newEntity)) {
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
            }

        });

        bondAssetRepo.saveAllAndFlush(bondList);
    }

}

package asset.data.explorer.service;

import asset.data.explorer.db.entity.BondEntity;
import asset.data.explorer.db.repository.BondAssetRepo;
import asset.data.explorer.mapper.BondMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.tinkoff.piapi.contract.v1.Bond;

import java.util.ArrayList;
import java.util.List;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final BondAssetRepo bondAssetRepo;
    private final BondMapper bondMapper;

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
            if (!entityMap.containsKey(bond.getUid())) {
                bondList.add(bondMapper.bondEntityFromBondDto(bond));
            }
        });

        bondAssetRepo.saveAllAndFlush(bondList);
    }

}

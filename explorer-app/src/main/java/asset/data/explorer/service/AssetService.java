package asset.data.explorer.service;

import asset.data.explorer.db.repository.BondAssetRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.tinkoff.piapi.contract.v1.Bond;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final BondAssetRepo bondAssetRepo;

    @Transactional
    public void loadBonds(List<Bond> bonds) {

        var ids = bonds.stream()
                .map(Bond::getUid)
                .toList();

    }

}

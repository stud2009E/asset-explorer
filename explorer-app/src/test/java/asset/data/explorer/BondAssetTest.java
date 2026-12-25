package asset.data.explorer;


import asset.data.tbank.AssetProvider;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.tinkoff.piapi.contract.v1.Bond;

import java.util.List;

public class BondAssetTest extends BaseTest {

    @Autowired
    private AssetProvider provider;

    @Test
    void testAsset() {
        List<Bond> bonds = provider.bonds();
        Assertions.assertEquals(1, bonds.size());
    }
}

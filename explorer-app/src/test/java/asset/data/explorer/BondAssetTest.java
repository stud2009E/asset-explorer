package asset.data.explorer;


import asset.data.explorer.db.repository.BondAssetRepo;
import asset.data.explorer.service.events.RefreshBondAssetEvent;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BondAssetTest extends BaseTest {

    @Autowired
    private ApplicationEventPublisher eventPublisher;
    @Autowired
    private BondAssetRepo repo;

    @Test
    void testAsset() {
        eventPublisher.publishEvent(new RefreshBondAssetEvent());
        assertEquals(2, repo.count());

        eventPublisher.publishEvent(new RefreshBondAssetEvent());
        assertEquals(3, repo.count());
    }
}

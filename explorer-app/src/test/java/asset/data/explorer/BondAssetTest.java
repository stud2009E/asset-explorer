package asset.data.explorer;


import asset.data.explorer.db.entity.RatingEntity;
import asset.data.explorer.db.repository.BondRepo;
import asset.data.explorer.db.repository.RatingRepo;
import asset.data.explorer.service.events.RefreshBondAssetEvent;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BondAssetTest extends BaseTest {

    @Autowired
    private ApplicationEventPublisher eventPublisher;
    @Autowired
    private BondRepo bondRepo;

    @Autowired
    private RatingRepo ratingRepo;

    @Test
    void testAsset() {
        eventPublisher.publishEvent(new RefreshBondAssetEvent());
        assertEquals(2, bondRepo.count());

        List<RatingEntity> ratingFirstSave = ratingRepo.getByBondUid("2dd3b003-aca2-4920-89ce-8d827c637372");
        assertEquals(2, ratingFirstSave.size());

        var agency1Exist = ratingFirstSave.stream()
                .anyMatch(rating -> "Agency1".equals(rating.getAgencyName()));
        assertTrue(agency1Exist);
        var agency2Exist = ratingFirstSave.stream()
                .anyMatch(rating -> "Agency2".equals(rating.getAgencyName()));
        assertTrue(agency2Exist);

        eventPublisher.publishEvent(new RefreshBondAssetEvent());
        assertEquals(3, bondRepo.count());

        List<RatingEntity> ratingSecondSave = ratingRepo.getByBondUid("2dd3b003-aca2-4920-89ce-8d827c637372");
        assertEquals(2, ratingSecondSave.size());

        agency1Exist = ratingSecondSave.stream()
                .anyMatch(rating -> "Agency1".equals(rating.getAgencyName()));
        assertFalse(agency1Exist);
        agency2Exist = ratingSecondSave.stream()
                .anyMatch(rating -> "Agency2".equals(rating.getAgencyName()));
        assertTrue(agency2Exist);
        var agency3Exist = ratingSecondSave.stream()
                .anyMatch(rating -> "Agency3".equals(rating.getAgencyName()));
        assertTrue(agency3Exist);
    }
}

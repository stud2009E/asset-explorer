package asset.data.explorer.db.repository;

import asset.data.explorer.db.entity.BondAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BondAssetRepo extends JpaRepository<BondAsset, String> {
}

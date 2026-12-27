package asset.data.explorer.db.repository;

import asset.data.explorer.db.entity.RatingEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RatingRepo extends JpaRepository<@NotNull RatingEntity, @NotNull UUID> {

    @Query("""
            select rating
            from RatingEntity rating
            where rating.bond.uid = :bondUid
            """)
    List<RatingEntity> getByBondUid(@Param("bondUid") String bondUid);

}

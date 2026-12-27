package asset.data.explorer.db.repository;

import asset.data.explorer.db.entity.BondEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BondRepo extends JpaRepository<@NotNull BondEntity, @NotNull String> {

    @Query("""
            select bond from BondEntity bond
            left join fetch bond.ratings
            where bond.uid in (:ids)
            """)
    List<BondEntity> getBondsWithRatingById(@Param("ids") List<String> ids);

}

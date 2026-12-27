package asset.data.explorer.db.repository;

import asset.data.explorer.db.entity.RatingEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RatingRepo extends JpaRepository<@NotNull RatingEntity, @NotNull UUID> {


}

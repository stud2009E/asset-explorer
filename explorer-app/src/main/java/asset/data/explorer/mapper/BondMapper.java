package asset.data.explorer.mapper;

import asset.data.explorer.db.entity.BondEntity;
import asset.data.explorer.db.entity.RatingEntity;
import com.google.protobuf.Timestamp;
import org.mapstruct.*;
import ru.tinkoff.piapi.contract.v1.Bond;
import ru.tinkoff.piapi.contract.v1.Rating;

import java.time.Instant;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BondMapper {

    @Mapping(target = "bond", ignore = true)
    @Mapping(target = "uid", ignore = true)
    void updateRating(RatingEntity newEntity, @MappingTarget RatingEntity oldEntity);

    RatingEntity bondRatingEntityFromDto(Rating dto);

    @Mapping(target = "ratings", ignore = true)
    BondEntity bondEntityFromBondDto(Bond dto);

    @Mapping(target = "ratings", ignore = true)
    void updateBond(BondEntity newEntity, @MappingTarget BondEntity oldEntity);

    default Instant map(Timestamp timestamp) {
        if (timestamp == null || timestamp.equals(Timestamp.getDefaultInstance())) {
            return null;
        }
        return Instant.ofEpochSecond(timestamp.getSeconds(), timestamp.getNanos());
    }

    default Timestamp map(Instant instant) {
        if (instant == null) {
            return Timestamp.getDefaultInstance();
        }
        return Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }
}

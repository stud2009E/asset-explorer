package asset.data.explorer.db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "bond_rating")
@NoArgsConstructor
@Setter
@Getter
public class BondRating {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uid;

    @Column(name = "agency_name")
    private String agencyName;

    @Column(name = "rating_level")
    private String ratingLevel;

    @Column(name = "rating_date")
    private LocalDate ratingDate;

    @Column(name = "forecast")
    private String forecast;

    @Column(name = "under_watch")
    private boolean underWatch;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "bond_uid",
            nullable = false, updatable = false,
            foreignKey = @ForeignKey(name = "fk_bond_asset_bond_rating_bond_uid")
    )
    private BondAsset bondAsset;
}

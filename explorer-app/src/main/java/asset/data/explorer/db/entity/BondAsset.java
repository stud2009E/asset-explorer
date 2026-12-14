package asset.data.explorer.db.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.tinkoff.piapi.contract.v1.BondType;
import ru.tinkoff.piapi.contract.v1.RealExchange;
import ru.tinkoff.piapi.contract.v1.RiskLevel;
import ru.tinkoff.piapi.contract.v1.SecurityTradingStatus;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "bond_asset")
@NoArgsConstructor
@Setter
@Getter
public class BondAsset {
    @Id
    @Column(updatable = false, nullable = false)
    private String uid;

    @Column(name = "figi", unique = true, nullable = false)
    private String figi;

    @Column(name = "ticker", unique = true, nullable = false)
    private String ticker;

    @Column(name = "class_code")
    private String classCode;

    @Column(name = "isin", unique = true, nullable = false)
    private String isin;

    @Column(name = "currency")
    private String currency;

    @Column(name = "name")
    private String name;

    @Column(name = "exchange")
    private String exchange;

    @Column(name = "country_of_risk")
    private String countryOfRisk;
    @Column(name = "country_of_risk_name")
    private String countryOfRiskName;

    @Column(name = "coupon_quantity_per_year")
    private int couponQuantityPerYear;

    @Column(name = "maturity_date")
    private LocalDate maturityDate;

//    @Column(name = "nominal")
//    private MoneyValue nominal;
//    @Column(name = "initial_nominal")
//    private MoneyValue initialNominal;

    @Column(name = "state_reg_date")
    private LocalDate stateRegDate;
    @Column(name = "placement_date")
    private LocalDate placementDate;
//    @Column(name = "placement_price")
//    private MoneyValue placementPrice;

//    @Column(name = "aci_value")
//    private MoneyValue aciValue;

    @Column(name = "sector")
    private String sector;

    @Column(name = "issue_kind")
    private String issueKind;
    @Column(name = "issue_size")
    private Long issueSize;
    @Column(name = "issue_size_plan")
    private Long issueSizePlan;

    @Column(name = "buy_available_flag")
    private Boolean buyAvailableFlag;
    @Column(name = "sell_available_flag")
    private Boolean sellAvailableFlag;
    @Column(name = "floating_coupon_flag")
    private Boolean floatingCouponFlag;
    @Column(name = "perpetual_flag")
    private Boolean perpetualFlag;
    @Column(name = "amortization_flag")
    private Boolean amortizationFlag;

//    @Column(name = "min_price_increment")
//    private Quotation minPriceIncrement;

    @Column(name = "for_iis_flag")
    private Boolean forIisFlag;
    @Column(name = "for_qual_investor_flag")
    private Boolean forQualInvestorFlag;
    @Column(name = "weekend_flag")
    private Boolean weekendFlag;
    @Column(name = "subordinated_flag")
    private Boolean subordinatedFlag;
    @Column(name = "liquidity_flag")
    private Boolean liquidityFlag;

    @Enumerated(EnumType.STRING)
    @Column(name = "trading_status")
    private SecurityTradingStatus tradingStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "real_exchange")
    private RealExchange realExchange;

    @Column(name = "position_uid")
    private String positionUid;

    @Column(name = "asset_uid")
    private String assetUid;

    @Column(name = "first_1min_candle_date")
    private LocalDate first1minCandleDate;

    @Column(name = "risk_level")
    @Enumerated(EnumType.STRING)
    private RiskLevel riskLevel;

    @Column(name = "bond_type")
    @Enumerated(EnumType.STRING)
    private BondType bondType;

    @Column(name = "call_date")
    private LocalDate callDate;

    @OneToMany(
            mappedBy = "bondAsset",
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private Set<BondRating> ratingList = new HashSet<>();
}

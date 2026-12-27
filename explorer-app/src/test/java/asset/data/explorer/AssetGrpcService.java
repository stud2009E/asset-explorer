package asset.data.explorer;

import com.google.protobuf.Timestamp;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;
import ru.tinkoff.piapi.contract.v1.*;

import java.util.List;

@GrpcService
public class AssetGrpcService extends InstrumentsServiceGrpc.InstrumentsServiceImplBase {

    private int count;

    @Override
    public void bonds(InstrumentsRequest request, StreamObserver<BondsResponse> responseObserver) {
        var list = count % 2 == 0 ? getFirstResponse() : getSecondResponse();

        var reply = BondsResponse.newBuilder()
                .addAllInstruments(list)
                .build();

        responseObserver.onNext(reply);
        responseObserver.onCompleted();

        count++;
    }

    List<Bond> getFirstResponse() {
        Bond bond = Bond.newBuilder()
                .setUid("2dd3b003-aca2-4920-89ce-8d827c637372")
                .setFigi("BBG00XH4W3N3")
                .setTicker("RU000A101RZ3")
                .setClassCode("TQCB")
                .setIsin("RU000A101RZ3")
                .setCurrency("rub")
                .setName("Республика Казахстан 11")
                .setExchange("moex_weekend_plus_bonds")
                .setCountryOfRisk("KZ")
                .setCountryOfRiskName("Республика Казахстан")
                .setCouponQuantityPerYear(2)
                .setSector("government")
                .setIssueKind("non_documentary")
                .setIssueSize(10_000_000)
                .setIssueSizePlan(10_000_000)
                .setBuyAvailableFlag(true)
                .addAllRatings(
                        List.of(
                                Rating.newBuilder()
                                        .setAgencyName("Agency1")
                                        .setRatingLevel("AA")
                                        .setRatingDate(Timestamp.newBuilder()
                                                .setSeconds(100_000L)
                                                .build())
                                        .build(),
                                Rating.newBuilder()
                                        .setAgencyName("Agency2")
                                        .setRatingLevel("AA+")
                                        .setRatingDate(Timestamp.newBuilder()
                                                .setSeconds(100_000L)
                                                .build())
                                        .build()))
                .build();

        Bond bond1 = Bond.newBuilder()
                .setUid("8a559159-c5bf-490c-a8a7-58b2f0094189")
                .setFigi("TCS00A10DT08")
                .setTicker("RU000A10DT08")
                .setClassCode("TQCB")
                .setIsin("RU000A10DT08")
                .setCurrency("rub")
                .setName("Газпром капитал БО-003Р-20")
                .setExchange("moex_weekend_plus_bonds")
                .setCountryOfRisk("RU")
                .setCountryOfRiskName("Российская Федерация")
                .setCouponQuantityPerYear(12)
                .setSector("financial")
                .setIssueKind("non_documentary")
                .setIssueSize(3_000_000)
                .setIssueSizePlan(3_000_000)
                .setBuyAvailableFlag(true)
                .build();

        return List.of(bond, bond1);
    }

    private List<Bond> getSecondResponse() {
        Bond bond = Bond.newBuilder()
                .setUid("2dd3b003-aca2-4920-89ce-8d827c637372")
                .setFigi("BBG00XH4W3N3")
                .setTicker("RU000A101RZ3")
                .setClassCode("TQCB")
                .setIsin("RU000A101RZ3")
                .setCurrency("rub")
                .setName("Республика Казахстан 11")
                .setExchange("moex_weekend_plus_bonds")
                .setCountryOfRisk("KZ")
                .setCountryOfRiskName("Республика Казахстан")
                .setCouponQuantityPerYear(2)
                .setSector("government")
                .setIssueKind("non_documentary")
                .setIssueSize(10_000_000)
                .setIssueSizePlan(10_000_000)
                .setBuyAvailableFlag(true)
                .addAllRatings(
                        List.of(
                                Rating.newBuilder()
                                        .setAgencyName("Agency3")
                                        .setRatingLevel("AA")
                                        .setRatingDate(Timestamp.newBuilder()
                                                .setSeconds(100_000L)
                                                .build())
                                        .build(),
                                Rating.newBuilder()
                                        .setAgencyName("Agency2")
                                        .setRatingLevel("AAA")
                                        .setRatingDate(Timestamp.newBuilder()
                                                .setSeconds(100_001L)
                                                .build())
                                        .build()))
                .build();

        Bond bond1 = Bond.newBuilder()
                .setUid("8a559159-c5bf-490c-a8a7-58b2f0094189")
                .setFigi("TCS00A10DT08")
                .setTicker("RU000A10DT08")
                .setClassCode("TQCB")
                .setIsin("RU000A10DT08")
                .setCurrency("rub")
                .setName("Газпром капитал БО-003Р-20")
                .setExchange("moex_weekend_plus_bonds")
                .setCountryOfRisk("RU")
                .setCountryOfRiskName("Российская Федерация")
                .setCouponQuantityPerYear(12)
                .setSector("financial")
                .setIssueKind("non_documentary")
                .setIssueSize(3_000_000)
                .setIssueSizePlan(3_000_000)
                .setBuyAvailableFlag(false)
                .build();

        Bond bond2 = Bond.newBuilder()
                .setUid("60dddf25-9d6b-43eb-a5cc-c4f11685c92b")
                .setFigi("BBG00JYHMLM8")
                .setTicker("RU000A0ZYR91")
                .setClassCode("TQCB")
                .setIsin("RU000A0ZYR91")
                .setCurrency("rub")
                .setName("ГТЛК БО 001Р-08")
                .setExchange("moex_weekend_plus_bonds")
                .setCountryOfRisk("RU")
                .setCountryOfRiskName("Российская Федерация")
                .setCouponQuantityPerYear(4)
                .setSector("financial")
                .setIssueKind("non_documentary")
                .setIssueSize(10_000_000)
                .setIssueSizePlan(10_000_000)
                .setBuyAvailableFlag(true)
                .build();

        return List.of(bond, bond1, bond2);
    }
}

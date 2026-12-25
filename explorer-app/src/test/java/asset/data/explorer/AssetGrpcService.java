package asset.data.explorer;

import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;
import ru.tinkoff.piapi.contract.v1.Bond;
import ru.tinkoff.piapi.contract.v1.BondsResponse;
import ru.tinkoff.piapi.contract.v1.InstrumentsRequest;
import ru.tinkoff.piapi.contract.v1.InstrumentsServiceGrpc;

import java.util.List;

@GrpcService
public class AssetGrpcService extends InstrumentsServiceGrpc.InstrumentsServiceImplBase {

    @Override
    public void bonds(InstrumentsRequest request, StreamObserver<BondsResponse> responseObserver) {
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
                .setIssueSize(10000000)
                .setIssueSizePlan(10000000)
                .setBuyAvailableFlag(true)
                .build();

        var reply = BondsResponse.newBuilder()
                .addAllInstruments(List.of(bond))
                .build();


        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}

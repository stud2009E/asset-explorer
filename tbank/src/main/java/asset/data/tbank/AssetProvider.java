package asset.data.tbank;

import com.google.protobuf.Timestamp;
import ru.tinkoff.piapi.contract.v1.*;
import ru.tinkoff.piapi.contract.v1.InstrumentsServiceGrpc.InstrumentsServiceBlockingStub;
import ru.ttech.piapi.core.connector.ServiceStubFactory;
import ru.ttech.piapi.core.connector.SyncStubWrapper;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Properties;

import static ru.ttech.piapi.core.connector.ConnectorConfiguration.loadFromProperties;

/**
 *
 */
public class AssetProvider {

    private final SyncStubWrapper<InstrumentsServiceBlockingStub> stubWrapper;

    public AssetProvider(Properties properties) {
        ServiceStubFactory serviceStubFactory = ServiceStubFactory.create(loadFromProperties(properties));
        stubWrapper = serviceStubFactory.newSyncService(InstrumentsServiceGrpc::newBlockingStub);
    }

    /**
     * Gets shares.
     */
    public List<Share> shares() {
        return stubWrapper.callSyncMethod(
                        stub -> stub.shares(InstrumentsRequest.getDefaultInstance()))
                .getInstrumentsList()
                .stream()
                .filter(share -> SecurityTradingStatus.SECURITY_TRADING_STATUS_DEALER_NORMAL_TRADING
                        .equals(share.getTradingStatus()))
                .toList();
    }

    /**
     * Get futures.
     */
    public List<Future> futures() {
        return stubWrapper.callSyncMethod(
                        stub -> stub.futures(InstrumentsRequest.getDefaultInstance()))
                .getInstrumentsList()
                .stream()
                .filter(future -> {
                    Timestamp ltd = future.getLastTradeDate();
                    LocalDate lastTradeDate = Instant.ofEpochSecond(ltd.getSeconds(), ltd.getNanos())
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate();

                    return LocalDate.now().plusDays(7).isAfter(lastTradeDate);
                })
                .toList();
    }

    /**
     * Get bonds.
     */
    public List<Bond> bonds() {
        return stubWrapper.callSyncMethod(stub -> stub.bonds(InstrumentsRequest.getDefaultInstance()))
                .getInstrumentsList()
                .stream()
                .filter(Bond::getBuyAvailableFlag)
                .toList();
    }

}

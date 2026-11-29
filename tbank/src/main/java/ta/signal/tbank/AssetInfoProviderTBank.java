package ta.signal.tbank;

import com.google.protobuf.Timestamp;
import lombok.extern.slf4j.Slf4j;
import ru.tinkoff.piapi.contract.v1.InstrumentsRequest;
import ru.tinkoff.piapi.contract.v1.InstrumentsServiceGrpc;
import ru.tinkoff.piapi.contract.v1.InstrumentsServiceGrpc.InstrumentsServiceBlockingStub;
import ru.tinkoff.piapi.contract.v1.SecurityTradingStatus;
import ru.ttech.piapi.core.connector.ConnectorConfiguration;
import ru.ttech.piapi.core.connector.ServiceStubFactory;
import ru.ttech.piapi.core.connector.SyncStubWrapper;
import ta.signal.base.asset.AssetInfo;
import ta.signal.base.asset.AssetType;
import ta.signal.base.provider.AssetInfoProvider;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Slf4j
public class AssetInfoProviderTBank implements AssetInfoProvider {

    private final SyncStubWrapper<InstrumentsServiceBlockingStub> stubWrapper;

    public AssetInfoProviderTBank(String piapiConfigPath) {
        ServiceStubFactory serviceStubFactory = ServiceStubFactory.create(
                ConnectorConfiguration.loadPropertiesFromResources(piapiConfigPath));

        stubWrapper = serviceStubFactory.newSyncService(InstrumentsServiceGrpc::newBlockingStub);
    }

    @Override
    public List<AssetInfo> info(AssetType type) {
        return List.of();
    }

    /**
     * Gets share info.
     *
     * @return Assets data.
     */
    private List<AssetInfo> shareInfo() {
        return stubWrapper.callSyncMethod(
                        stub -> stub.shares(InstrumentsRequest.getDefaultInstance()))
                .getInstrumentsList().stream()
                .filter(share -> SecurityTradingStatus.SECURITY_TRADING_STATUS_DEALER_NORMAL_TRADING
                        .equals(share.getTradingStatus()))
                .map(asset ->
                        new AssetInfo(asset.getUid(), asset.getTicker(), AssetType.SHARE, asset.getName()))
                .toList();
    }

    private List<AssetInfo> futureInfo() {
        return stubWrapper.callSyncMethod(
                        stub -> stub.futures(InstrumentsRequest.getDefaultInstance()))
                .getInstrumentsList().stream()
                .filter(future -> {
                    Timestamp ltd = future.getLastTradeDate();
                    LocalDate lastTradeDate = Instant.ofEpochSecond(ltd.getSeconds(), ltd.getNanos())
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate();

                    return LocalDate.now().plusMonths(3).isAfter(lastTradeDate);
                }).map(asset ->
                        new AssetInfo(asset.getUid(), asset.getTicker(), AssetType.FUTURE, asset.getName()))
                .toList();
    }

}

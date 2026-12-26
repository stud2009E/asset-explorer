package asset.data.explorer.service;

import asset.data.explorer.service.events.RefreshBondAssetEvent;
import asset.data.tbank.AssetProvider;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.ListUtils;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SchedulerManager {

    private final ApplicationEventPublisher eventPublisher;
    private final AssetService assetService;
    private final AssetProvider assetProvider;

    @EventListener(classes = ApplicationReadyEvent.class,
            condition = "@environment.getProperty('app.config.scheduler.app-ready-start')")
    public void onAppReady() {
        eventPublisher.publishEvent(new RefreshBondAssetEvent());
    }

    @EventListener(RefreshBondAssetEvent.class)
    public void refreshBondAsset() {
        ListUtils.partition(assetProvider.bonds(), 50)
                .forEach(assetService::loadBonds);
    }


}

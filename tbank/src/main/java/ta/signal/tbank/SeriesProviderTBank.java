package ta.signal.tbank;

import lombok.extern.slf4j.Slf4j;
import org.ta4j.core.BarSeries;
import org.ta4j.core.BaseBarSeriesBuilder;
import ru.tinkoff.piapi.contract.v1.CandleInterval;
import ru.ttech.piapi.core.connector.ConnectorConfiguration;
import ru.ttech.piapi.strategy.candle.backtest.BarData;
import ru.ttech.piapi.strategy.candle.backtest.BarsLoader;
import ru.ttech.piapi.strategy.candle.backtest.TimeHelper;
import ta.signal.base.asset.AssetInfo;
import ta.signal.base.asset.CandleDuration;
import ta.signal.base.asset.TimeFrame;
import ta.signal.base.provider.SeriesProvider;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.concurrent.Executors;
import java.util.stream.StreamSupport;

/**
 * Load bars.
 */
@Slf4j
public class SeriesProviderTBank implements SeriesProvider {

    private final BarsLoader loader;

    public SeriesProviderTBank(String piapiConfigPath, String candlesDownloadPath) {
        loader = new BarsLoader(candlesDownloadPath,
                ConnectorConfiguration.loadPropertiesFromResources(piapiConfigPath),
                Executors.newCachedThreadPool());
    }

    @Override
    public BarSeries getSeries(AssetInfo info, TimeFrame tf) {
        ZonedDateTime from = tf.getFrom();
        ZonedDateTime to = tf.getTo();
        CandleDuration interval = tf.getInterval();

        log.debug("Load data ticker {} interval: {}, period: {} - {}",
                info.getTicker(), tf.getInterval(), from.toLocalDateTime(), to.toLocalDateTime());

        Iterable<BarData> bars = loader
                .loadBars(info.getId(), Utils.toTBankInterval(interval), from.toLocalDate(), to.toLocalDate());

        BarSeries series = new BaseBarSeriesBuilder()
                .withName(info.getTicker() + " " + interval.name())
                .build();

        StreamSupport.stream(bars.spliterator(), false)
                .map(bar -> {

                    CandleInterval tInterval = Utils.toTBankInterval(interval);
                    ZonedDateTime startTime = TimeHelper.roundFloorStartTime(
                            ZonedDateTime.parse(bar.getStartTime()), tInterval);
                    ZonedDateTime endTime = TimeHelper.getEndTime(startTime, tInterval);

                    return series.barBuilder()
                            .timePeriod(Utils.duration(interval))
                            .endTime(endTime.toInstant())
                            .openPrice(bar.getOpen())
                            .closePrice(bar.getClose())
                            .lowPrice(bar.getLow())
                            .highPrice(bar.getHigh())
                            .volume(bar.getVolume())
                            .build();
                }).forEach(series::addBar);

        if (!series.isEmpty()) {
            var lastBarEndTime = series.getLastBar().getEndTime();
            log.debug("last bar end time: {}", LocalDateTime.ofInstant(lastBarEndTime, ZoneId.systemDefault()));
        }

        return series;
    }
}

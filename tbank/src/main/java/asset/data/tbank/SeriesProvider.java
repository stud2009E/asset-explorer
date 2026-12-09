package asset.data.tbank;

import lombok.extern.slf4j.Slf4j;
import org.ta4j.core.BarSeries;
import org.ta4j.core.BaseBarSeriesBuilder;
import ru.ttech.piapi.strategy.candle.backtest.BarData;
import ru.ttech.piapi.strategy.candle.backtest.BarsLoader;
import ru.ttech.piapi.strategy.candle.backtest.TimeHelper;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.Executors;
import java.util.stream.StreamSupport;

import static ru.ttech.piapi.core.connector.ConnectorConfiguration.loadFromProperties;

/**
 * Load bars.
 */
@Slf4j
public class SeriesProvider {

    private final BarsLoader loader;

    public SeriesProvider(Properties properties, String candlesDownloadPath) {
        loader = new BarsLoader(candlesDownloadPath, loadFromProperties(properties), Executors.newCachedThreadPool());
    }

    public BarSeries getSeries(String id, TimeFrame tf) {
        var interval = Objects.requireNonNull(tf.interval());
        Iterable<BarData> bars = loader.loadBars(id, interval, tf.startDate(), tf.endDate());
        BarSeries series = new BaseBarSeriesBuilder()
                .withName(id + " " + interval)
                .build();

        StreamSupport.stream(bars.spliterator(), false)
                .map(bar -> {
                    ZonedDateTime startTime = TimeHelper.roundFloorStartTime(
                            ZonedDateTime.parse(bar.getStartTime()), interval);
                    ZonedDateTime endTime = TimeHelper.getEndTime(startTime, interval);

                    return series.barBuilder()
                            .timePeriod(tf.duration())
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

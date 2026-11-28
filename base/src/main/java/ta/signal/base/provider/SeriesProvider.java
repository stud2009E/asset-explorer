package ta.signal.base.provider;

import org.ta4j.core.BarSeries;
import ta.signal.base.asset.AssetInfo;
import ta.signal.base.asset.TimeFrame;


/**
 * Provides access to historical market data for specified assets and time ranges.
 */
public interface SeriesProvider {

    BarSeries getSeries(AssetInfo info, TimeFrame tf);
}
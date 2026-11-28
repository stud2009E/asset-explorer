package ta.signal.base.asset;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.ta4j.core.BarSeries;

@RequiredArgsConstructor
@Getter
@Builder
@EqualsAndHashCode
public class AssetData {

    private final AssetInfo info;

    private final TimeFrame timeFrame;

    private final BarSeries barSeries;
}
package ta.signal.base.signal;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.ta4j.core.Rule;
import ta.signal.base.asset.Direction;
import ta.signal.base.asset.TimeFrame;

@RequiredArgsConstructor
@Getter
@EqualsAndHashCode
@Builder
public class Signal {
    private final String name;

    private final String ticker;

    private final Direction direction;

    private final Rule rule;

    private final TimeFrame timeFrame;
}

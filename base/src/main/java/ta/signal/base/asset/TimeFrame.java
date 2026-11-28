package ta.signal.base.asset;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.ZonedDateTime;

@RequiredArgsConstructor
@Getter
@EqualsAndHashCode
public class TimeFrame {

    private final CandleInterval interval;

    private final ZonedDateTime from;

    private final ZonedDateTime to;
}

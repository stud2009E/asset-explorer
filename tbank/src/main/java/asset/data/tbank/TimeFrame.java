package asset.data.tbank;

import ru.tinkoff.piapi.contract.v1.CandleInterval;

import javax.xml.crypto.NoSuchMechanismException;
import java.time.Duration;
import java.time.LocalDate;

public record TimeFrame(CandleInterval interval, LocalDate startDate, LocalDate endDate) {

    public Duration duration() {
        return switch (interval) {
            case CANDLE_INTERVAL_HOUR -> Duration.ofHours(1);
            case CANDLE_INTERVAL_4_HOUR -> Duration.ofHours(4);
            case CANDLE_INTERVAL_DAY -> Duration.ofDays(1);
            case CANDLE_INTERVAL_WEEK -> Duration.ofDays(7);
            default -> throw new NoSuchMechanismException("Interval of " + interval + " not used!");
        };
    }

}

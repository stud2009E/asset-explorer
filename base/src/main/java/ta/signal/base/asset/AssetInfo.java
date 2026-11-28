package ta.signal.base.asset;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@EqualsAndHashCode
public class AssetInfo {
    private final String id;

    private final String ticker;

    private final AssetType type;

    private final String description;
}
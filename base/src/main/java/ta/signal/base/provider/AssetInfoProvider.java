package ta.signal.base.provider;

import ta.signal.base.asset.AssetInfo;
import ta.signal.base.asset.AssetType;

import java.util.List;

/**
 * Get assets info.
 */
public interface AssetInfoProvider {

    List<AssetInfo> info(AssetType type);
}

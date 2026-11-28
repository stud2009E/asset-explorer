package ta.signal.base.provider;

import ta.signal.base.asset.AssetInfo;

import java.util.List;

/**
 * Get assets info.
 */
public interface AssetInfoProvider {

    List<AssetInfo> getInfo();

}

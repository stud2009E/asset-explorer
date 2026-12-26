package asset.data.explorer.config;

import asset.data.tbank.AssetProvider;
import asset.data.tbank.SeriesProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
@RequiredArgsConstructor
public class Config {

    @Bean
    @ConditionalOnMissingBean
    public AssetProvider assetProvider(@Value("${invest.connector.token}") String token) {
        var properties = new Properties();
        properties.put("token", token);

        return new AssetProvider(properties);
    }

    @Bean
    @ConditionalOnMissingBean
    public SeriesProvider seriesProvider(@Value("${invest.connector.token}") String token) {
        var properties = new Properties();
        properties.put("token", token);

        return new SeriesProvider(properties, "/candles");
    }

}

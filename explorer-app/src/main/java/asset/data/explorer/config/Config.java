package asset.data.explorer.config;

import asset.data.tbank.AssetProvider;
import asset.data.tbank.SeriesProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
@RequiredArgsConstructor
public class Config {

    @Bean
    public Properties connectProperties(@Value("${invest.connector.token}") String token) {
        var properties = new Properties();
        properties.put("token", token);

        return properties;
    }

    @Bean
    public AssetProvider assetProvider(@Qualifier("connectProperties") Properties properties) {
        return new AssetProvider(properties);
    }

    @Bean
    public SeriesProvider seriesProvider(@Qualifier("connectProperties") Properties properties) {
        return new SeriesProvider(properties, "/candles");
    }

}

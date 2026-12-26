package asset.data.explorer;

import asset.data.tbank.AssetProvider;
import asset.data.tbank.SeriesProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.util.TestSocketUtils;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Properties;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        useMainMethod = SpringBootTest.UseMainMethod.WHEN_AVAILABLE,
        properties = {
                "app.datasource.schema=asset_explorer",
                "INVEST_TOKEN=secret_token",

                "spring.grpc.test.enabled=false",
                "spring.ssl.bundle.jks.grpc-test.keystore.location=classpath:test-server.jks",
                "spring.ssl.bundle.jks.grpc-test.keystore.password=changeit",
                "spring.ssl.bundle.jks.grpc-test.key.password=changeit",
                "spring.grpc.server.ssl.enabled=true",
                "spring.grpc.server.ssl.bundle=grpc-test",

                "app.scheduler.app-ready-start=false"
        }
)
@Testcontainers
@Import({BaseTest.TestConfig.class, AssetGrpcService.class})
class BaseTest {

    static final int GRPC_PORT = TestSocketUtils.findAvailableTcpPort();
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("app.datasource.url", postgres::getJdbcUrl);
        registry.add("app.datasource.username", postgres::getUsername);
        registry.add("app.datasource.password", postgres::getPassword);

        registry.add("spring.grpc.server.port", () -> GRPC_PORT);
        registry.add("tbank.api.target", () -> "localhost:" + GRPC_PORT);
    }

    @TestConfiguration
    static class TestConfig {

        @Primary
        @Bean
        public AssetProvider testAssetProvider(@Value("${invest.connector.token}") String token,
                                               @Value("${tbank.api.target}") String target) {
            var props = new Properties();
            props.put("target", target);
            props.put("token", token);
            props.put("connection.ssl.insecure", "true");
            props.put("connection.ssl.secure-internal", "false");

            return new AssetProvider(props);
        }

        @Primary
        @Bean
        public SeriesProvider seriesProvider(@Value("${invest.connector.token}") String token,
                                             @Value("${tbank.api.target}") String target) {
            var props = new Properties();
            props.put("target", target);
            props.put("token", token);
            props.put("connection.ssl.insecure", "true");
            props.put("connection.ssl.secure-internal", "false");

            return new SeriesProvider(props, "/candles");
        }
    }

}

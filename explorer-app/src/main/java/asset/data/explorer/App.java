package asset.data.explorer;

import asset.data.tbank.AssetProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class App {

    @Autowired
    private AssetProvider assetProvider;

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}

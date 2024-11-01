package be.kdg.water.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

import java.time.LocalDateTime;

@ConfigurationProperties(prefix = "water")
@ConfigurationPropertiesScan
public class AppEigenschappen {
    private int maxBunkerOperatiesPerDag;
    private LocalDateTime currentTime;

    public LocalDateTime getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(LocalDateTime currentTime) {
        this.currentTime = currentTime;
    }

    public int getMaxBunkerOperatiesPerDag() {
        return maxBunkerOperatiesPerDag;
    }

    public void setMaxBunkerOperatiesPerDag(int maxBunkerOperatiesPerDag) {
        this.maxBunkerOperatiesPerDag = maxBunkerOperatiesPerDag;
    }
}

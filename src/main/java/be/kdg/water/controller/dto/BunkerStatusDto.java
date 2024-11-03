package be.kdg.water.controller.dto;

import be.kdg.water.domain.util.BunkerStatus;

public class BunkerStatusDto {
    private String status;

    public BunkerStatusDto() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BunkerStatus getBunkerStatus() {
        return BunkerStatus.valueOf(status);
    }
}

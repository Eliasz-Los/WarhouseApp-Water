package be.kdg.water.messages.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public class InkoopOrderMessage implements Serializable {
    private long aankoopOrderNr;
    private double capaciteit;
    private String regels;
    private String grondstofType;
    private LocalDateTime datum;

    public InkoopOrderMessage(long aankoopOrderNr, double capaciteit, String regels, String grondstofType, LocalDateTime datum) {
        this.aankoopOrderNr = aankoopOrderNr;
        this.capaciteit = capaciteit;
        this.regels = regels;
        this.grondstofType = grondstofType;
        this.datum = datum;
    }

    public LocalDateTime getDatum() {
        return datum;
    }

    public void setDatum(LocalDateTime datum) {
        this.datum = datum;
    }

    public long getAankoopOrderNr() {
        return aankoopOrderNr;
    }

    public void setAankoopOrderNr(long aankoopOrderNr) {
        this.aankoopOrderNr = aankoopOrderNr;
    }

    public double getCapaciteit() {
        return capaciteit;
    }

    public void setCapaciteit(double capaciteit) {
        this.capaciteit = capaciteit;
    }

    public String getRegels() {
        return regels;
    }

    public void setRegels(String regels) {
        this.regels = regels;
    }

    public String getGrondstofType() {
        return grondstofType;
    }

    public void setGrondstofType(String grondstofType) {
        this.grondstofType = grondstofType;
    }
}

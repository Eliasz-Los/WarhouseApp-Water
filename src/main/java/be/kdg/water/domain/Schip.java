package be.kdg.water.domain;

import be.kdg.water.domain.util.SchipStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Schip {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String naam;
    private long schipNr;
    private double capaciteitInTon;
    private long aankoopOrderNr;
    private String grondstofType;

    @Enumerated(EnumType.STRING)
    private SchipStatus status;

    @ManyToOne()
    private Laadkade laadkade;

    public Schip(String naam, long schipNr, double capaciteitInTon, long aankoopOrderNr, String grondstofType, SchipStatus status, Laadkade laadkade) {
        this.naam = naam;
        this.schipNr = schipNr;
        this.capaciteitInTon = capaciteitInTon;
        this.aankoopOrderNr = aankoopOrderNr;
        this.grondstofType = grondstofType;
        this.status = status;
        this.laadkade = laadkade;
    }

    protected Schip() {}

    public long getAankoopOrderNr() {
        return aankoopOrderNr;
    }

    public UUID getId() {
        return id;
    }

    public String getNaam() {
        return naam;
    }

    public long getSchipNr() {
        return schipNr;
    }


    public double getCapaciteitInTon() {
        return capaciteitInTon;
    }

    public Laadkade getLaadkade() {
        return laadkade;
    }


    public SchipStatus getStatus() {
        return status;
    }

    public void setStatus(SchipStatus status) {
        this.status = status;
    }

    public String getGrondstofType() {
        return grondstofType;
    }

    public void setGrondstofType(String grondstofType) {
        this.grondstofType = grondstofType;
    }
}

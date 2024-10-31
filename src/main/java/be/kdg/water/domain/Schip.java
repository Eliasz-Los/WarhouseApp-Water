package be.kdg.water.domain;

import be.kdg.water.domain.util.SchipStatus;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Schip {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String naam;
    private long schipNr;
    private double capaciteit;
    @Enumerated(EnumType.STRING)
    private SchipStatus status;

    @ManyToOne()
    private Laadkade laadkade;

    public Schip(String naam, long schipNr, double capaciteit, SchipStatus status) {
        this.naam = naam;
        this.schipNr = schipNr;
        this.capaciteit = capaciteit;
        this.status = status;
    }

    protected Schip() {}


    public UUID getId() {
        return id;
    }

    public String getNaam() {
        return naam;
    }

    public long getSchipNr() {
        return schipNr;
    }

    public void setNaam(String naam) {
        this.naam = naam;
    }

    public double getCapaciteit() {
        return capaciteit;
    }

    public Laadkade getLaadkade() {
        return laadkade;
    }

    public void setCapaciteit(double capaciteit) {
        this.capaciteit = capaciteit;
    }


    public SchipStatus getStatus() {
        return status;
    }

    public void setStatus(SchipStatus status) {
        this.status = status;
    }
}

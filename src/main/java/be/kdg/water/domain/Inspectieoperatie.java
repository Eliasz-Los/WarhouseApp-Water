package be.kdg.water.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Inspectieoperatie {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private long schipNr;
    private LocalDateTime tijdStip;
    private boolean goedgekeurd; //default true

    public Inspectieoperatie(long schipNr, LocalDateTime tijdStip, boolean goedgekeurd) {
        this.schipNr = schipNr;
        this.tijdStip = tijdStip;
        this.goedgekeurd = goedgekeurd;
    }
    protected Inspectieoperatie() {}

    public UUID getId() {
        return id;
    }

    public long getSchipNr() {
        return schipNr;
    }

    public LocalDateTime getTijdStip() {
        return tijdStip;
    }

    public boolean isGoedgekeurd() {
        return goedgekeurd;
    }
}

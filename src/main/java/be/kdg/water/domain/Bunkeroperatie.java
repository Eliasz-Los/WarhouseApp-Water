package be.kdg.water.domain;

import be.kdg.water.domain.util.BunkerStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Bunkeroperatie {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private long schipNr;
    private LocalDateTime tijdStip;
    @Enumerated(EnumType.STRING)
    private BunkerStatus status;

    public Bunkeroperatie(long schipNr, LocalDateTime tijdStip, BunkerStatus status) {
        this.schipNr = schipNr;
        this.tijdStip = tijdStip;
        this.status = status;
    }
    protected Bunkeroperatie() {}

    public UUID getId() {
        return id;
    }

    public long getSchipNr() {
        return schipNr;
    }

    public LocalDateTime getTijdStip() {
        return tijdStip;
    }

    public BunkerStatus getStatus() {
        return status;
    }

    public void setStatus(BunkerStatus status) {
        this.status = status;
    }
}

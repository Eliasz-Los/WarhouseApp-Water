package be.kdg.water.domain;

import be.kdg.water.domain.util.BunkerStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Bunkeroperatie {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private long schipNr;
    private LocalDateTime tijdStip;
    private BunkerStatus status;
//TODO: bunker status onnodig miss: Bunkeroperatie: "Deze hele operatie werd in de haven uitgevoerd
// en om de scope te beperken bestaat deze operatie enkel uit het tijdstip en het scheepsnummer."

    public Bunkeroperatie(long schipNr, LocalDateTime tijdStip, BunkerStatus status) {
        this.schipNr = schipNr;
        this.tijdStip = tijdStip;
        this.status = status;
    }
    protected Bunkeroperatie() {}

    public long getSchipNr() {
        return schipNr;
    }

    public LocalDateTime getTijdStip() {
        return tijdStip;
    }

    public BunkerStatus getStatus() {
        return status;
    }
}

package be.kdg.water.domain;

import be.kdg.water.domain.util.BunkerStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Dockoperatie {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private LocalDateTime arriveerTijd;
    private LocalDateTime vertrekTijd;

    @OneToOne
    private Inspectieoperatie inspectieoperatie;
    @OneToOne
    private Bunkeroperatie bunkeroperatie;
    @ManyToOne
    private Laadkade laadkade;

    public Dockoperatie(LocalDateTime arriveerTijd, LocalDateTime vertrekTijd) {
        this.arriveerTijd = arriveerTijd;
        this.vertrekTijd = vertrekTijd;
    }

    protected Dockoperatie() {}

    public LocalDateTime getArriveerTijd() {
        return arriveerTijd;
    }

    public LocalDateTime getVertrekTijd() {
        return vertrekTijd;
    }

}

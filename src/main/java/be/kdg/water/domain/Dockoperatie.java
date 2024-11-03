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
    //TODO: ka nweg
    private long schipNr;

    @OneToOne(fetch = FetchType.EAGER)
    private Inspectieoperatie inspectieoperatie;
    @OneToOne(fetch = FetchType.EAGER)
    private Bunkeroperatie bunkeroperatie;
    @ManyToOne()
    private Laadkade laadkade;

    public Dockoperatie(LocalDateTime arriveerTijd, LocalDateTime vertrekTijd, long schipNr) {
        this.arriveerTijd = arriveerTijd;
        this.vertrekTijd = vertrekTijd;
        this.schipNr = schipNr;
    }

    protected Dockoperatie() {}

    public UUID getId() {
        return id;
    }

    public LocalDateTime getArriveerTijd() {
        return arriveerTijd;
    }

    public LocalDateTime getVertrekTijd() {
        return vertrekTijd;
    }

    public long getSchipNr() {
        return schipNr;
    }

    public Boolean getDockoperatieStatus(){
        return inspectieoperatie.isGoedgekeurd() && bunkeroperatie.getStatus().equals(BunkerStatus.COMPLETED);
    }

    public Inspectieoperatie getInspectieoperatie() {
        return inspectieoperatie;
    }

    public Bunkeroperatie getBunkeroperatie() {
        return bunkeroperatie;
    }

    public Laadkade getLaadkade() {
        return laadkade;
    }

    public void setLaadkade(Laadkade laadkade) {
        this.laadkade = laadkade;
    }

    public void setBunkeroperatie(Bunkeroperatie bunkeroperatie) {
        this.bunkeroperatie = bunkeroperatie;
    }

    public void setInspectieoperatie(Inspectieoperatie inspectieoperatie) {
        this.inspectieoperatie = inspectieoperatie;
    }
}

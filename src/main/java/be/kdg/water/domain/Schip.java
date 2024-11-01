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

    @Enumerated(EnumType.STRING)
    private SchipStatus status;

    @ManyToOne()
    private Laadkade laadkade;

    public Schip(String naam, long schipNr, double capaciteitInTon, long aankoopOrderNr, SchipStatus status, Laadkade laadkade) {
        this.naam = naam;
        this.schipNr = schipNr;
        this.capaciteitInTon = capaciteitInTon;
        this.aankoopOrderNr = aankoopOrderNr;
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


    public SchipStatus checkStatus(){
        LocalDateTime now = LocalDateTime.now();
        var operaties = laadkade.getDockoperaties();
        for (Dockoperatie operatie : operaties) {
            if(operatie.getArriveerTijd().isBefore(now) && operatie.getVertrekTijd().isAfter(now)) {
                if (operatie.getInspectieoperatie().getTijdStip().isBefore(operatie.getVertrekTijd()) && operatie.getBunkeroperatie().getTijdStip().isBefore(operatie.getVertrekTijd())) {
                    return operatie.getInspectieoperatie().isGoedgekeurd() ? SchipStatus.LOADING : SchipStatus.DOCKED;
                }
            }
        }

        return SchipStatus.DEPARTED;
    }
}

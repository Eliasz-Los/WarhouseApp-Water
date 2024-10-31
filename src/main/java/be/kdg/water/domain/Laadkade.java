package be.kdg.water.domain;

import jakarta.persistence.*;

import java.util.Collection;
import java.util.UUID;

@Entity
public class Laadkade {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String locatie;

    @OneToMany(mappedBy = "laadkade", fetch = FetchType.EAGER)
    private Collection<Schip> schepen;
    @OneToMany(mappedBy = "laadkade", fetch = FetchType.EAGER)
    private Collection<Dockoperatie> dockoperaties;

    public Laadkade(String locatie) {
        this.locatie = locatie;
    }

    protected Laadkade() {}


    public String getLocatie() {
        return locatie;
    }

    public Collection<Schip> getSchepen() {
        return schepen;
    }

    public Collection<Dockoperatie> getDockoperaties() {
        return dockoperaties;
    }

    public UUID getId() {
        return this.id;
    }
}

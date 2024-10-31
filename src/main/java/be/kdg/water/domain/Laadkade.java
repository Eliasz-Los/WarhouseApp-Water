package be.kdg.water.domain;

import jakarta.persistence.*;

import java.util.Collection;
import java.util.UUID;

@Entity
public class Laadkade {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String Locatie;

    @OneToMany(mappedBy = "laadkade")
    private Collection<Schip> schepen;
    @OneToMany(mappedBy = "laadkade")
    private Collection<Dockoperatie> dockoperaties;

    public Laadkade(String locatie) {
        Locatie = locatie;
    }

    protected Laadkade() {}
}

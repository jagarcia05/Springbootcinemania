package azarquiel.cinemania.entidades;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "protagonista", schema = "cinemania")
public class Protagonista {
    @Id
    @Column(name = "idprotagonista", nullable = false, length = 15)
    private String idprotagonista;

    @Column(name = "nombre", length = 80)
    private String nombre;

    @OneToMany(mappedBy = "idprotagonista")
    private Set<azarquiel.cinemania.entidades.Reparto> repartos = new LinkedHashSet<>();

    public Protagonista(){

    }
    public Protagonista(String idprotagonista,String Nombre){
        this.idprotagonista = idprotagonista;
        this.nombre= Nombre;
    }

    public String getIdprotagonista() {
        return idprotagonista;
    }

    public void setIdprotagonista(String idprotagonista) {
        this.idprotagonista = idprotagonista;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<azarquiel.cinemania.entidades.Reparto> getRepartos() {
        return repartos;
    }

    public void setRepartos(Set<azarquiel.cinemania.entidades.Reparto> repartos) {
        this.repartos = repartos;
    }

}
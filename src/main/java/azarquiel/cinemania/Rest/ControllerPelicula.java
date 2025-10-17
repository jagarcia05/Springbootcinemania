package azarquiel.cinemania.Rest;

import azarquiel.cinemania.Service.ServicioPelicula;
import azarquiel.cinemania.dto.PeliculaDto;
import azarquiel.cinemania.entidades.Pelicula;
import azarquiel.cinemania.errors.PeliculaExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class ControllerPelicula {

    private ServicioPelicula servicioPelicula;
    @Autowired
    public ControllerPelicula(ServicioPelicula servicioPelicula) {
        this.servicioPelicula = servicioPelicula;
    }


    @GetMapping("/peliculas")
    public List<PeliculaDto> getPeliculas() {
        return servicioPelicula.getPeliculas();
    }
    @GetMapping("/pelicula/{id}")
    public PeliculaDto getPeliculaId(@PathVariable String id) {
        return servicioPelicula.getPeliculaId(id);
    }
    @PostMapping("/pelicula")
    public void addPelicula(@RequestBody PeliculaDto pelicula) {
        servicioPelicula.addPelicula(pelicula);
    }
    @DeleteMapping("/pelicula/{id}")
    public void deletePelicula(@PathVariable String id) {
        servicioPelicula.deletePelicula(id);
    }
    @PutMapping("/pelicula")
    public void updatePelicula(@RequestBody PeliculaDto pelicula) {
        if (servicioPelicula.getPeliculaId(pelicula.getIdpelicula()) == null)
            throw new PeliculaExcepcion("No se ha encontrado la pelicula");
        else{
            servicioPelicula.updatePelicula(pelicula);
        }

    }
}

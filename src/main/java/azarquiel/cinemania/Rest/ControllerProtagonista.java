package azarquiel.cinemania.Rest;

import azarquiel.cinemania.Service.ServicioProtagonista;

import azarquiel.cinemania.dto.ProtagonistaDto;
import azarquiel.cinemania.errors.GlobalHandler;
import azarquiel.cinemania.errors.PeliculaExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.net.ProtocolException;
import java.util.List;
@RestController
public class ControllerProtagonista {
    private ServicioProtagonista servicioProtagonista;

    @Autowired
    public ControllerProtagonista(ServicioProtagonista servicioProtagonista) {
        this.servicioProtagonista = servicioProtagonista;
    }
    @GetMapping("/protagonistas")
    public List<ProtagonistaDto> getProtagonistas() {

        return servicioProtagonista.getProtagonistas();
    }
    @PostMapping("/protagonista")
    public void addProtagonista(@RequestBody ProtagonistaDto protagonista) {
        servicioProtagonista.addProtagonista(protagonista);
    }

    @DeleteMapping
    public void deleteProtagonista(@RequestBody String id) {
        if (servicioProtagonista.getProtagonistaId(id) != null)
            throw new PeliculaExcepcion("No se ha encontrado el protagonista");
        else {
            servicioProtagonista.deleteProtagonista(id);
        }

    }
    @PutMapping("/protagonista")
    public void updateProtagonista(@RequestBody ProtagonistaDto protagonista) {
        servicioProtagonista.updateProtagonista(protagonista);
    }



}

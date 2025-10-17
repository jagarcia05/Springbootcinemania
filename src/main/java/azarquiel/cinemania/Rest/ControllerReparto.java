package azarquiel.cinemania.Rest;


import azarquiel.cinemania.Service.ServicioReparto;
import azarquiel.cinemania.dto.RepartoDto;
import azarquiel.cinemania.entidades.RepartoId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ControllerReparto {

    private ServicioReparto servicioReparto;

    @Autowired
    public ControllerReparto(ServicioReparto servicioReparto) {
        this.servicioReparto = servicioReparto;
    }
    @GetMapping("/reparto")
    public void getReparto() {
        servicioReparto.getReparto();
    }
    @GetMapping("/reparto/{id}")
    public void getRepartoId(RepartoId id) {
        servicioReparto.getRepartoId(id);
    }
    @PostMapping("/reparto")
    public void addReparto(RepartoDto reparto) {
        servicioReparto.addReparto(reparto);
    }
    @DeleteMapping("/reparto/{id}")
    public void deleteReparto(RepartoId id) {
        servicioReparto.deleteReparto(id);
    }
    @PutMapping("/reparto")
    public void updateReparto(RepartoDto reparto) {
        servicioReparto.updateReparto(reparto);
    }


}

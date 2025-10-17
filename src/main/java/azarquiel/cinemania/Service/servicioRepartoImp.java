package azarquiel.cinemania.Service;

import azarquiel.cinemania.dao.RepartoRepository;
import azarquiel.cinemania.dto.RepartoDto;
import azarquiel.cinemania.entidades.Reparto;
import azarquiel.cinemania.entidades.RepartoId;
import azarquiel.cinemania.errors.RepartoExcepcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
public class servicioRepartoImp implements ServicioReparto {

    private RepartoRepository repartoRepository;

    @Autowired
    public servicioRepartoImp(RepartoRepository repartoRepository) {
        this.repartoRepository = repartoRepository;
    }


    @Override
    public List<RepartoDto> getReparto() {
        List <Reparto> repartos = repartoRepository.findAll();
        List <RepartoDto> repartoDtos = new ArrayList<>();
        for (Reparto reparto : repartos) {
            repartoDtos.add(new RepartoDto(reparto.getIdpelicula(), reparto.getIdprotagonista(), reparto.getPapel()));
        }
        return repartoDtos;

    }

    @Override
    public RepartoDto getRepartoId(RepartoId repartoId) {
        Reparto reparto = repartoRepository.findById(repartoId).get();
        RepartoDto repartoDto;
        if (reparto != null) {

         repartoDto  = new RepartoDto(reparto.getIdpelicula(), reparto.getIdprotagonista(), reparto.getPapel());
         return repartoDto;
        }else {
            throw new RepartoExcepcion("No se ha encontrado el reparto");
        }

    }

    @Override
    public void addReparto(RepartoDto repartoDto) {
        Reparto reparto1 = new Reparto(repartoDto.getIdIdpelicula(),repartoDto.getIdIdprotagonista(),repartoDto.getPapel());
        repartoRepository.save(reparto1);

    }

    @Override
    public void deleteReparto(RepartoId repartoId) {
       Reparto reparto = repartoRepository.findById(repartoId).get();
       if (reparto != null) {
           repartoRepository.deleteById(repartoId);
         }else{
              throw new RepartoExcepcion("No se ha encontrado el reparto");
       }
    }

    @Override
    public void updateReparto(RepartoDto reparto) {
        Reparto reparto1 = new Reparto(reparto.getIdIdpelicula(),reparto.getIdIdprotagonista(),reparto.getPapel());
        repartoRepository.save(reparto1);

    }
}

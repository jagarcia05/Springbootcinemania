package azarquiel.cinemania.Service;

import azarquiel.cinemania.dao.PeliculaRepository;
import azarquiel.cinemania.dto.PeliculaDto;
import azarquiel.cinemania.entidades.Pelicula;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.jpa.EntityManagerFactoryAccessor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicioPeliculaImp implements ServicioPelicula {

    private PeliculaRepository peliculaRepository;

    @Autowired
    public ServicioPeliculaImp(PeliculaRepository peliculaRepository, EntityManagerFactoryAccessor entityManagerFactoryAccessor) {
        this.peliculaRepository = peliculaRepository;

    }


    @Override
    public List<PeliculaDto> getPeliculas() {
        List <Pelicula> peliculas = peliculaRepository.findAll();
        List <PeliculaDto> peliculaDtos = peliculas.stream()
                .map(pelicula -> new PeliculaDto(pelicula.getTitulo(), pelicula.getIdpelicula())).toList();


        return peliculaDtos;
    }

    @Override
    public PeliculaDto getPeliculaId(String id) {
        Pelicula pelicula = peliculaRepository.findById(id).get();
        PeliculaDto peliculaDto;
        if (pelicula != null) {
           peliculaDto= new PeliculaDto(pelicula.getTitulo(), pelicula.getIdpelicula());

        }else{
            throw new RuntimeException("No se ha encontrado la pelicula");

        }
        return peliculaDto;


    }

    @Override
    public void addPelicula(PeliculaDto peliculaDto) {

    Pelicula pelicula = new Pelicula(peliculaDto.getIdpelicula(), peliculaDto.getTitulo());


    peliculaRepository.save(pelicula);
    }

    @Override
    public void deletePelicula(String id) {
        peliculaRepository.deleteById(id);

    }

    @Override
    public void updatePelicula(PeliculaDto peliculaDto) {
        Pelicula pelicula = new Pelicula(peliculaDto.getIdpelicula(), peliculaDto.getTitulo());
        peliculaRepository.save(pelicula);

    }
}

package azarquiel.cinemania.dto;

import azarquiel.cinemania.entidades.Pelicula;

public class PeliculaDto {
    private String idpelicula;
    private String titulo;


    public PeliculaDto(String titulo, String idpelicula) {
        this.titulo = titulo;
        this.idpelicula = idpelicula;
    }

    public PeliculaDto() {
    }



    public String getIdpelicula() {
        return idpelicula;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setIdpelicula(String idpelicula) {
        this.idpelicula = idpelicula;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "PeliculaDto{" +
                "idpelicula='" + idpelicula + '\'' +
                ", titulo='" + titulo + '\'' +
                '}';
    }
}

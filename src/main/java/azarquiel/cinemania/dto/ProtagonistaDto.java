package azarquiel.cinemania.dto;

public class ProtagonistaDto {

    private String protagonistaid;
    private String nombre;

    public ProtagonistaDto(String protagonistaid, String nombre) {
        this.protagonistaid = protagonistaid;
        this.nombre = nombre;
    }

    public String getProtagonistaid() {
        return protagonistaid;
    }

    public void setProtagonistaid(String protagonistaid) {
        this.protagonistaid = protagonistaid;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "ProtagonistaDto{" +
                "protagonistaid='" + protagonistaid + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}

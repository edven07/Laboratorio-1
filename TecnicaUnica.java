
import java.util.Random;

public class TecnicaUnica {
    private String nombre;
    private String efecto;
    private int probabilidad;

    public TecnicaUnica(String nombre, String efecto, int probabilidad) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.probabilidad = probabilidad;
    }

    public boolean intentarActivar() {
        Random rand = new Random();
        int num = rand.nextInt(101);
        return num <= probabilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEfecto() {
        return efecto;
    }

    public int getProbabilidad() {
        return probabilidad;
    }
}
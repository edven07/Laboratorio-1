public class Pokemon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private TecnicaUnica tecnicaUnica;

    public Pokemon(String nombre, String tipo, int ataque, int defensa, TecnicaUnica tecnicaUnica) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.tecnicaUnica = tecnicaUnica;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public TecnicaUnica getTecnicaUnica() {
        return tecnicaUnica;
    }
}

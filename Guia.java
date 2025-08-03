public class Guia {
    private String nombre;
    private Pokemon[] pokemons = new Pokemon[4];
    private int rondasGanadas = 0;

    public Guia(String nombre, Pokemon p1, Pokemon p2, Pokemon p3, Pokemon p4) {
        this.nombre = nombre;
        this.pokemons[0] = p1;
        this.pokemons[1] = p2;
        this.pokemons[2] = p3;
        this.pokemons[3] = p4;
    }

    public String getNombre() {
        return nombre;
    }

    public Pokemon getPokemon(int ronda) {
        return pokemons[ronda % 4]; // elige diferente en cada ronda
    }

    public void incrementarRondasGanadas() {
        rondasGanadas++;
    }

    public int getRondasGanadas() {
        return rondasGanadas;
    }
}

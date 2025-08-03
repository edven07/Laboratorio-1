public class Main {
    public static void main(String[] args) {
        TecnicaUnica llamaFinal = new TecnicaUnica("Llama Final", "aumenta ataque", 30);
        TecnicaUnica escudoNatural = new TecnicaUnica("Escudo Natural", "aumenta defensa", 30);

        Guia ash = new Guia("Ash",
                new Pokemon("Charizard", "Fuego", 50, 40, llamaFinal),
                new Pokemon("Bulbasaur", "Planta", 40, 35, escudoNatural),
                new Pokemon("Pikachu", "Eléctrico", 55, 30, llamaFinal),
                new Pokemon("Squirtle", "Agua", 40, 30, escudoNatural)
        );

        Guia misty = new Guia("Misty",
                new Pokemon("Blastoise", "Agua", 45, 50, escudoNatural),
                new Pokemon("Charmander", "Fuego", 50, 30, llamaFinal),
                new Pokemon("Pidgey", "Normal", 30, 25, escudoNatural),
                new Pokemon("Jigglypuff", "Normal", 20, 20, escudoNatural)
        );

        Combate combate = new Combate(ash, misty);
        combate.iniciarCombate();
    }
}


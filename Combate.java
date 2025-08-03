import java.util.Scanner;

public class Combate {
    private Guia guia1;
    private Guia guia2;

    public Combate(Guia guia1, Guia guia2) {
        this.guia1 = guia1;
        this.guia2 = guia2;
    }

    public void iniciarCombate() {
        Scanner scanner = new Scanner(System.in);
        for (int ronda = 0; ronda < 4; ronda++) {
            System.out.println("\nRonda " + (ronda+1));

            Pokemon p1 = guia1.getPokemon(ronda);
            Pokemon p2 = guia2.getPokemon(ronda);

            System.out.println(guia1.getNombre() + " elige a " + p1.getNombre());
            System.out.println(guia2.getNombre() + " elige a " + p2.getNombre());

            System.out.print(guia1.getNombre() + ", ¿deseas usar técnica única? (s/n): ");
            boolean usaTecnica1 = scanner.nextLine().equalsIgnoreCase("s");

            System.out.print(guia2.getNombre() + ", ¿deseas usar técnica única? (s/n): ");
            boolean usaTecnica2 = scanner.nextLine().equalsIgnoreCase("s");

            int fuerzaTotal1 = p1.getAtaque() + p1.getDefensa();
            int fuerzaTotal2 = p2.getAtaque() + p2.getDefensa();

            if (usaTecnica1 && p1.getTecnicaUnica().intentarActivar()) {
                System.out.println("Técnica activada: " + p1.getTecnicaUnica().getNombre());
                if (p1.getTecnicaUnica().getEfecto().equals("aumenta ataque")) fuerzaTotal1 += 15;
                if (p1.getTecnicaUnica().getEfecto().equals("aumenta defensa")) fuerzaTotal1 += 20;
            }

            if (usaTecnica2 && p2.getTecnicaUnica().intentarActivar()) {
                System.out.println("Técnica activada: " + p2.getTecnicaUnica().getNombre());
                if (p2.getTecnicaUnica().getEfecto().equals("aumenta ataque")) fuerzaTotal2 += 15;
                if (p2.getTecnicaUnica().getEfecto().equals("aumenta defensa")) fuerzaTotal2 += 20;
            }

            System.out.println(guia1.getNombre() + " fuerza total: " + fuerzaTotal1);
            System.out.println(guia2.getNombre() + " fuerza total: " + fuerzaTotal2);

            if (fuerzaTotal1 > fuerzaTotal2) {
                System.out.println("Gana " + guia1.getNombre());
                guia1.incrementarRondasGanadas();
            } else if (fuerzaTotal2 > fuerzaTotal1) {
                System.out.println("Gana " + guia2.getNombre());
                guia2.incrementarRondasGanadas();
            } else {
                System.out.println("Empate en la ronda.");
            }
        }

        System.out.println("\n--- Resultado Final ---");
        System.out.println(guia1.getNombre() + ": " + guia1.getRondasGanadas() + " rondas ganadas.");
        System.out.println(guia2.getNombre() + ": " + guia2.getRondasGanadas() + " rondas ganadas.");
    }
}
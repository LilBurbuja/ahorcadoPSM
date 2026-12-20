package ahorcado;

import java.util.Scanner;

public class JuegoConsola {

    private static final String[] PALABRAS = {
        "ORDENADOR", "TECLADO", "PANTALLA",
        "AHORCADO", "JAVA", "RATON",
        "CALIDAD", "MOODLE", "ASIGNATURA", "PROFESOR"
    };

    public void run() {
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("JUEGO DEL AHORCADO");
        System.out.println("1. Jugar contra el sistema");
        System.out.println("2. Competición entre dos jugadores");
        System.out.print("Selecciona una opción: ");
        
        String opcion = entrada.nextLine().trim();
        while (!opcion.equals("1") && !opcion.equals("2")) {
            System.out.print("Introduce una opción válida: ");
            opcion = entrada.nextLine().trim();
        }
        
        if (opcion.equals("1")) {
            Ahorcado juego = new Ahorcado(PALABRAS);
            jugarPartida(entrada, juego);
        } else {
            jugarCompeticion(entrada);
        }
        
        entrada.close();
    }

    private void mostrarProgreso(Ahorcado juego) {

        String progreso = juego.getProgreso();

        System.out.print("Palabra: ");

        for (int i = 0; i < progreso.length(); i++) {
            System.out.print(progreso.charAt(i) + " ");
        }

        System.out.println();
    }
    
    private char leerLetra(Scanner entrada) {
        System.out.print("Introduce una letra: ");
        String texto = entrada.nextLine().trim();

        while (texto.length() != 1 || !Character.isLetter(texto.charAt(0))) {
            System.out.print("Introduce una única letra válida: ");
            texto = entrada.nextLine().trim();
        }

        return Character.toUpperCase(texto.charAt(0));
    }
    
    private void mostrarFallos(int fallos) {
        System.out.println("Fallos: " + fallos);
        System.out.println(DibujoAhorcado.representar(fallos));
    }
    
    private void mostrarResultado(Ahorcado juego) {
        if (juego.haGanado()) {
            System.out.println("¡Enhorabuena! Has ganado la partida.");
        } else {
            System.out.println("Has perdido la partida. Has agotado los intentos.");
        }
    }
    
    private void jugarPartida(Scanner entrada, Ahorcado juego) {

        mostrarProgreso(juego);

        while (!juego.haTerminado()) {
            char letra = leerLetra(entrada);
            juego.probarLetra(letra);
            mostrarFallos(juego.getFallos());
            mostrarProgreso(juego);
        }

        mostrarResultado(juego);
    }
    
    private void jugarCompeticion(Scanner entrada) {

        Competicion competicion = new Competicion();
        int partida = 1;

        while (!competicion.haTerminado()) {
            int jugador = competicion.getJugadorQueEligePalabra();
            int adversario;
            if(jugador == 1) {
            	adversario = 2;
            }
            else {
            	adversario = 1;
            }

            System.out.println("PARTIDA " + partida);
            System.out.println("Jugador " + jugador + ", introduce la palabra secreta:");
            String palabra = leerPalabraSecreta(entrada);
            Ahorcado juego = new Ahorcado(palabra);
            System.out.println("Turno del jugador " + adversario);

            jugarPartida(entrada, juego);
            competicion.registrarResultado(juego.haGanado());

            mostrarMarcador(competicion);

            if (!competicion.haTerminado()) {
                competicion.alternarJugadores();
                partida++;
            }
        }

        mostrarGanador(competicion);
    }
    
    private String leerPalabraSecreta(Scanner entrada) {

        System.out.println("El adversario debe apartar la mirada.");
        System.out.print("Introduce la palabra secreta: ");
        String palabra = entrada.nextLine().trim();

        while (palabra.isEmpty() || !palabra.chars().allMatch(Character::isLetter)) {
            System.out.print("Introduce una palabra válida: ");
            palabra = entrada.nextLine().trim();
        }

        for (int i = 0; i < 50; i++) {
            System.out.println();
        }

        return palabra.toUpperCase();
    }
    
    //Método auxiliar de progreso de la competición. No está en diagr. de clases
    private void mostrarMarcador(Competicion competicion) {

        System.out.println("----- MARCADOR -----");
        System.out.println("Jugador 1: " + competicion.getVictorias(1));
        System.out.println("Jugador 2: " + competicion.getVictorias(2));
        System.out.println("--------------------");
    }
    
  //Método auxiliar de progreso de la competición. No está en diagr. de clases
    private void mostrarGanador(Competicion competicion) {
        int ganador;
        if (competicion.getVictorias(1) == 3) {
            ganador = 1;
        } else {
            ganador = 2;
        }

        System.out.println("FIN DE LA COMPETICIÓN");
        System.out.println("¡El jugador " + ganador + " ha ganado la competición!");
    }
}
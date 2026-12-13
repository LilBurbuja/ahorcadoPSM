package ahorcado;

import java.util.Scanner;

public class JuegoConsola {

    private static final String[] PALABRAS = {
        "ORDENADOR", "TECLADO", "PANTALLA",
        "AHORCADO", "JAVA", "RATON",
        "CALIDAD", "MOODLE", "ASIGNATURA", "PROFESOR"
    };

    public void run() {
        Ahorcado juego = new Ahorcado(PALABRAS);
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("JUEGO DEL AHORCADO");
        mostrarProgreso(juego);

        while (!juego.haTerminado()) {
            char letra = leerLetra(entrada);
            juego.probarLetra(letra);
            mostrarFallos(juego.getFallos());
            mostrarProgreso(juego);
        }
        
        mostrarResultado(juego);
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
}
package ahorcado;

public class JuegoConsola {

    private static final String[] PALABRAS = {
        "ORDENADOR", "TECLADO", "PANTALLA",
        "AHORCADO", "JAVA", "RATON",
        "CALIDAD", "MOODLE", "ASIGNATURA", "PROFESOR"
    };

    public void run() {
        Ahorcado juego = new Ahorcado(PALABRAS);

        System.out.println("JUEGO DEL AHORCADO");
        mostrarProgreso(juego);
    }

    private void mostrarProgreso(Ahorcado juego) {

        String progreso = juego.getProgreso();

        System.out.print("Palabra: ");

        for (int i = 0; i < progreso.length(); i++) {
            System.out.print(progreso.charAt(i) + " ");
        }

        System.out.println();
    }
}
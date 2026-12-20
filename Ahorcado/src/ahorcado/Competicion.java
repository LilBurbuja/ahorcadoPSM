package ahorcado;

public class Competicion {

    private int jugadorQueEligePalabra;
    private int[] victorias;

    public Competicion() {
        jugadorQueEligePalabra = 1;
        victorias = new int[2];
    }

    public int getJugadorQueEligePalabra() {
        return jugadorQueEligePalabra;
    }

    //Nuevo método que no está en diagrama de clases
    public void alternarJugadores() {
        if (jugadorQueEligePalabra == 1) {
            jugadorQueEligePalabra = 2;
        } else {
            jugadorQueEligePalabra = 1;
        }
    }
    
    public int getVictorias(int jugador) {
        return victorias[jugador - 1];
    }
    
    public void registrarResultado(boolean ganaAdivinador) {
        int ganador;
        if (ganaAdivinador) {
            if(jugadorQueEligePalabra == 1) {
            	ganador = 2;
            } else {
            	ganador = 1;
            }
        } else {
            ganador = jugadorQueEligePalabra;
        }

        victorias[ganador - 1]++;
    }
    
    public boolean haTerminado() {
        return victorias[0] == 3 || victorias[1] == 3;
    }
}
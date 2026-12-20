package ahorcado;

public class Competicion {

    private int jugadorQueEligePalabra;

    public Competicion() {
        jugadorQueEligePalabra = 1;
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
}
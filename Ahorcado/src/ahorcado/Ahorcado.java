package ahorcado;

import java.util.Arrays;
import java.util.Random;
import java.util.ArrayList;

public class Ahorcado {

    private static final int MAX_FALLOS = 6;
    private String palabraSecreta;
    private char[] progreso;
    private int fallos;
    private ArrayList<Character> letrasUsadas = new ArrayList<>();

    //Partida contra el sistema
    public Ahorcado(String[] palabras) {
        palabraSecreta = elegirPalabra(palabras);
        progreso = new char[palabraSecreta.length()];
        Arrays.fill(progreso, '_');
        fallos = 0;
    }
    
    //Partida entre dos jugadores
    public Ahorcado(String palabra) {
        palabraSecreta = palabra.toUpperCase();
        progreso = new char[palabraSecreta.length()];
        Arrays.fill(progreso, '_');
        fallos = 0;
    }

    private String elegirPalabra(String[] palabras) {
        Random random = new Random();
        int posicion = random.nextInt(palabras.length);
        return palabras[posicion];
    }

    public String getProgreso() {
        return new String(progreso);
    }
    
    public void probarLetra(char letra) {
    	letra = Character.toUpperCase(letra);
        if (letrasUsadas.contains(letra)) {
            return;
        }

        letrasUsadas.add(letra);
    	boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }
        if(!acierto && fallos < MAX_FALLOS) {
        	fallos++;
        }
    }
    
    public int getFallos() {
        return fallos;
    }
    
    public boolean haTerminado() {
        return fallos >= MAX_FALLOS || haGanado();
    }
    
    public boolean haGanado() {
        return !getProgreso().contains("_");
    }
}
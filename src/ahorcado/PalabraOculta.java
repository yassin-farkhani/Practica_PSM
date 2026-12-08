package ahorcado;

import java.util.Arrays;

public class PalabraOculta {

    private static final char OCULTA = '_';

    private final String palabra;
    private final char[] descubiertas;

    public PalabraOculta(String palabra) {
        this.palabra = palabra.toUpperCase();
        this.descubiertas = new char[this.palabra.length()];
        Arrays.fill(descubiertas, OCULTA);
    }

    public String mostrar() {
        StringBuilder resultado = new StringBuilder();
        for (char letra : descubiertas) {
            resultado.append(letra).append(' ');
        }
        return resultado.toString().trim();
    }

    public boolean intentarLetra(char letra) {
        char mayuscula = Character.toUpperCase(letra);
        boolean acierto = false;
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == mayuscula) {
                descubiertas[i] = mayuscula;
                acierto = true;
            }
        }
        return acierto;
    }

    public boolean estaCompleta() {
        for (char letra : descubiertas) {
            if (letra == OCULTA) {
                return false;
            }
        }
        return true;
    }

    public String getPalabra() {
        return palabra;
    }
}
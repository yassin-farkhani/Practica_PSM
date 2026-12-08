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

    public String getPalabra() {
        return palabra;
    }
}
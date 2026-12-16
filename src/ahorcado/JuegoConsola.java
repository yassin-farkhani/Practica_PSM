package ahorcado;

import java.io.Console;
import java.nio.charset.Charset;
import java.util.Scanner;

public class JuegoConsola {

    private final Scanner entrada = crearEntrada();
    private final Diccionario diccionario = new Diccionario();
    private final DibujoAhorcado dibujo = new DibujoAhorcado();

    private static Scanner crearEntrada() {
        Console consola = System.console();
        Charset codificacion = consola != null ? consola.charset() : Charset.defaultCharset();
        return new Scanner(System.in, codificacion);
    }

    public void jugar() {
        Partida partida = new Partida(diccionario.palabraAleatoria());
        System.out.println("=== JUEGO DEL AHORCADO ===");

        while (!partida.haTerminado()) {
            mostrarEstado(partida);
            char letra = leerLetra();
            ResultadoJugada resultado = partida.jugarLetra(letra);
            switch (resultado) {
                case ACIERTO -> System.out.println("Bien: la letra " + letra + " está en la palabra.");
                case FALLO -> System.out.println("La letra " + letra + " no está en la palabra.");
                case REPETIDA -> System.out.println("Ya habías introducido la letra " + letra
                        + ". No cuenta como intento.");
            }
        }

        mostrarEstado(partida);
        mostrarResultado(partida);
    }

    private void mostrarResultado(Partida partida) {
        System.out.println();
        if (partida.haGanado()) {
            System.out.println("¡HAS GANADO! Has adivinado la palabra " + partida.getPalabraSecreta()
                    + " con " + partida.getFallos() + " fallo(s).");
        } else {
            System.out.println("HAS PERDIDO. Has agotado los " + Partida.MAX_FALLOS
                    + " intentos. La palabra era " + partida.getPalabraSecreta() + ".");
        }
    }

    private void mostrarEstado(Partida partida) {
        System.out.println();
        System.out.println(dibujo.dibujar(partida.getFallos()));
        System.out.println("Palabra: " + partida.getPalabraMostrada());
        System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
        System.out.println("Letras usadas: " + partida.getLetrasUsadas());
    }

    private char leerLetra() {
        while (true) {
            System.out.print("Introduce una letra: ");
            String texto = entrada.nextLine().trim().toUpperCase();
            if (esLetraValida(texto)) {
                return texto.charAt(0);
            }
            System.out.println("Entrada no válida. Escribe una sola letra (A-Z o Ñ).");
        }
    }

    private boolean esLetraValida(String texto) {
        return texto.matches("[A-ZÑ]");
    }
}
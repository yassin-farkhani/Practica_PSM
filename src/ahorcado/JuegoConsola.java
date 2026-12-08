package ahorcado;

import java.util.Scanner;

public class JuegoConsola {

    private final Scanner entrada = new Scanner(System.in);
    private final Diccionario diccionario = new Diccionario();

    public void jugar() {
        PalabraOculta palabra = new PalabraOculta(diccionario.palabraAleatoria());
        System.out.println("=== JUEGO DEL AHORCADO ===");

        while (!palabra.estaCompleta()) {
            mostrarEstado(palabra);
            char letra = leerLetra();
            if (palabra.intentarLetra(letra)) {
                System.out.println("Bien: la letra " + letra + " está en la palabra.");
            } else {
                System.out.println("La letra " + letra + " no está en la palabra.");
            }
        }

        System.out.println();
        System.out.println("Palabra completa: " + palabra.getPalabra());
    }

    private void mostrarEstado(PalabraOculta palabra) {
        System.out.println();
        System.out.println("Palabra: " + palabra.mostrar());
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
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
        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println();
        if (leerModo() == 1) {
            jugarUnJugador();
        } else {
            jugarDosJugadores();
        }
    }

    private int leerModo() {
        while (true) {
            System.out.println("1. Un jugador contra el sistema");
            System.out.println("2. Dos jugadores (al mejor de cinco)");
            String texto = leerLinea("Elige un modo: ").trim();
            if (texto.equals("1") || texto.equals("2")) {
                return Integer.parseInt(texto);
            }
            System.out.println("Opción no válida. Escribe 1 o 2.");
            System.out.println();
        }
    }

    private void jugarUnJugador() {
        Partida partida = new Partida(diccionario.palabraAleatoria());
        jugarPartida(partida);
        mostrarResultado(partida);
    }

        private void jugarDosJugadores() {
        Jugador primero = new Jugador(leerNombre(1));
        Jugador segundo = new Jugador(leerNombre(2));
        Competicion competicion = new Competicion(primero, segundo);

        while (!competicion.haTerminado()) {
            System.out.println("--- Partida " + (competicion.getPartidasJugadas() + 1)
                    + " de " + Competicion.PARTIDAS_MAXIMAS + " ---");
            System.out.println(competicion.getProponente().getNombre() + " propone la palabra y "
                    + competicion.getAdivinador().getNombre() + " la adivina.");
            System.out.println();
            Partida partida = new Partida(leerPalabraSecreta(competicion.getProponente()));
            jugarPartida(partida);
            mostrarResultado(partida);
            Jugador ganadorPartida = competicion.registrarPartida(partida.haGanado());
            System.out.println("Punto para " + ganadorPartida.getNombre() + ".");
            System.out.println("Marcador: " + competicion.getMarcador());
            System.out.println();
        }
        mostrarGanador(competicion);
    }

    private void mostrarGanador(Competicion competicion) {
        Jugador ganador = competicion.getGanador();
        System.out.println("=== FIN DE LA COMPETICIÓN ===");
        System.out.println("Partidas jugadas: " + competicion.getPartidasJugadas());
        System.out.println("Marcador final: " + competicion.getMarcador());
        System.out.println("¡" + ganador.getNombre() + " gana la competición con "
                + ganador.getVictorias() + " victorias!");
    }

    private void jugarPartida(Partida partida) {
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
            System.out.println();
        }
        mostrarEstado(partida);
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
        System.out.println(dibujo.dibujar(partida.getFallos()));
        System.out.println("Palabra: " + partida.getPalabraMostrada());
        System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
        System.out.println("Letras usadas: " + partida.getLetrasUsadas());
    }

    private String leerNombre(int numero) {
        while (true) {
            String nombre = leerLinea("Nombre del jugador " + numero + ": ").trim();
            if (!nombre.isEmpty()) {
                return nombre;
            }
            System.out.println("El nombre no puede estar vacío.");
            System.out.println();
        }
    }

    private String leerPalabraSecreta(Jugador proponente) {
        while (true) {
            String palabra = leerOculto(proponente.getNombre()
                    + ", escribe la palabra secreta (no se mostrará): ").trim().toUpperCase();
            if (esPalabraValida(palabra)) {
                return palabra;
            }
            System.out.println("Palabra no válida. Usa al menos 3 letras (A-Z o Ñ), sin tildes ni espacios.");
            System.out.println();
        }
    }

    private String leerOculto(String mensaje) {
        Console consola = System.console();
        if (consola != null) {
            char[] caracteres = consola.readPassword(mensaje);
            System.out.println();
            return caracteres == null ? "" : new String(caracteres);
        }
        String texto = leerLinea(mensaje);
        System.out.println("\n".repeat(50));
        return texto;
    }

    private String leerLinea(String mensaje) {
        System.out.print(mensaje);
        String texto = entrada.nextLine();
        System.out.println();
        return texto;
    }

    private boolean esPalabraValida(String palabra) {
        return palabra.matches("[A-ZÑ]{3,}");
    }

    private char leerLetra() {
        while (true) {
            String texto = leerLinea("Introduce una letra: ").trim().toUpperCase();
            if (esLetraValida(texto)) {
                return texto.charAt(0);
            }
            System.out.println("Entrada no válida. Escribe una sola letra (A-Z o Ñ).");
            System.out.println();
        }
    }

    private boolean esLetraValida(String texto) {
        return texto.matches("[A-ZÑ]");
    }
}
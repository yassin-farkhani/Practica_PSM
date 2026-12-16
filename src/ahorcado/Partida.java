package ahorcado;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Partida {

    public static final int MAX_FALLOS = 6;

    private final PalabraOculta palabra;
    private final Set<Character> letrasUsadas = new LinkedHashSet<>();
    private int fallos;

    public Partida(String palabraSecreta) {
        this.palabra = new PalabraOculta(palabraSecreta);
        this.fallos = 0;
    }

    public ResultadoJugada jugarLetra(char letra) {
        char mayuscula = Character.toUpperCase(letra);
        if (!letrasUsadas.add(mayuscula)) {
            return ResultadoJugada.REPETIDA;
        }
        if (palabra.intentarLetra(mayuscula)) {
            return ResultadoJugada.ACIERTO;
        }
        fallos++;
        return ResultadoJugada.FALLO;
    }

    public String getLetrasUsadas() {
        return letrasUsadas.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(" "));
    }

    public boolean haGanado() {
        return palabra.estaCompleta();
    }

    public boolean haPerdido() {
        return fallos >= MAX_FALLOS;
    }

    public boolean haTerminado() {
        return haGanado() || haPerdido();
    }

    public int getFallos() {
        return fallos;
    }

    public String getPalabraMostrada() {
        return palabra.mostrar();
    }

    public String getPalabraSecreta() {
        return palabra.getPalabra();
    }
}
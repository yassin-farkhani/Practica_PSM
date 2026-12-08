package ahorcado;

import java.util.List;
import java.util.Random;

public class Diccionario {

    private static final List<String> PALABRAS = List.of(
            "ORDENADOR", "TECLADO", "PROGRAMA", "VARIABLE", "COMPILADOR",
            "PANTALLA", "FUNCION", "ALGORITMO", "MEMORIA", "SERVIDOR");

    private final Random aleatorio = new Random();

    public String palabraAleatoria() {
        return PALABRAS.get(aleatorio.nextInt(PALABRAS.size()));
    }
}
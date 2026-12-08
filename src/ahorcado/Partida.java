package ahorcado;

public class Partida {

    public static final int MAX_FALLOS = 6;

    private final PalabraOculta palabra;
    private int fallos;

    public Partida(String palabraSecreta) {
        this.palabra = new PalabraOculta(palabraSecreta);
        this.fallos = 0;
    }

    public boolean jugarLetra(char letra) {
        boolean acierto = palabra.intentarLetra(letra);
        if (!acierto) {
            fallos++;
        }
        return acierto;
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
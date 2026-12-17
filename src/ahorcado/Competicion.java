package ahorcado;

public class Competicion {

    public static final int PARTIDAS_MAXIMAS = 5;
    public static final int VICTORIAS_NECESARIAS = 3;

    private final Jugador[] jugadores;
    private int partidasJugadas;

    public Competicion(Jugador primero, Jugador segundo) {
        this.jugadores = new Jugador[] {primero, segundo};
        this.partidasJugadas = 0;
    }

    public Jugador getProponente() {
        return jugadores[partidasJugadas % 2];
    }

    public Jugador getAdivinador() {
        return jugadores[(partidasJugadas + 1) % 2];
    }

    public Jugador registrarPartida(boolean palabraAdivinada) {
        Jugador ganador = palabraAdivinada ? getAdivinador() : getProponente();
        ganador.sumarVictoria();
        partidasJugadas++;
        return ganador;
    }

    public boolean haTerminado() {
        return partidasJugadas >= PARTIDAS_MAXIMAS
                || jugadores[0].getVictorias() >= VICTORIAS_NECESARIAS
                || jugadores[1].getVictorias() >= VICTORIAS_NECESARIAS;
    }

    public Jugador getGanador() {
        return jugadores[0].getVictorias() > jugadores[1].getVictorias() ? jugadores[0] : jugadores[1];
    }

    public String getMarcador() {
        return jugadores[0].getNombre() + " " + jugadores[0].getVictorias() + " - "
                + jugadores[1].getVictorias() + " " + jugadores[1].getNombre();
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }
}
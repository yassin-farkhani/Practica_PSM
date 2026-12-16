package ahorcado;

public class Competicion {

    public static final int PARTIDAS_MAXIMAS = 5;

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

    public void registrarPartida() {
        partidasJugadas++;
    }

    public boolean haTerminado() {
        return partidasJugadas >= PARTIDAS_MAXIMAS;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }
}
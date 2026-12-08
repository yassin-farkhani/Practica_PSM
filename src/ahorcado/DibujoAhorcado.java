package ahorcado;

public class DibujoAhorcado {

    public String dibujar(int fallos) {
        String cabeza = fallos >= 1 ? "O" : " ";
        String cuerpo = fallos >= 2 ? "|" : " ";
        String brazoIzquierdo = fallos >= 3 ? "/" : " ";
        String brazoDerecho = fallos >= 4 ? "\\" : " ";
        String piernaIzquierda = fallos >= 5 ? "/" : " ";
        String piernaDerecha = fallos >= 6 ? "\\" : " ";

        return String.join("\n",
                "  +---+",
                "  |   |",
                "  " + cabeza + "   |",
                " " + brazoIzquierdo + cuerpo + brazoDerecho + "  |",
                " " + piernaIzquierda + " " + piernaDerecha + "  |",
                "      |",
                "=========");
    }
}
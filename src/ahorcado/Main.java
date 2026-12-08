package ahorcado;

public class Main {

    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();
        PalabraOculta palabra = new PalabraOculta(diccionario.palabraAleatoria());

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("Palabra: " + palabra.mostrar());
        System.out.println("(" + palabra.getPalabra().length() + " letras)");
    }
}
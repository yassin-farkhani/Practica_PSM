# Diseño de clases - Versión 1.0

## Alcance

Incluido en v1.0 (issues #2 a #5):
- Selección de una palabra de un conjunto predefinido y representación con guiones.
- Introducción de letras y visualización de las acertadas en todas sus posiciones.
- Registro de fallos y dibujo progresivo del ahorcado, con un máximo de 6 intentos fallidos.
- Fin de la partida con mensaje de victoria o de derrota.

Fuera de v1.0 (previsto para v1.1):
- Modo de competición entre dos jugadores.
- Control de letras repetidas (issue #8). En v1.0, repetir una letra fallada cuenta como un nuevo fallo.

## Criterio de diseño

Se separa la lógica del juego de la entrada y salida por consola. Las reglas de la partida no dependen de cómo se leen o muestran los datos, lo que mantiene las clases pequeñas y facilita ampliar el juego en v1.1 sin rehacer lo existente.

## Clases

| Clase | Responsabilidad | Métodos principales | Issue |
|---|---|---|---|
| `Diccionario` | Guardar la lista de palabras predefinidas y elegir una al azar | `palabraAleatoria()` | #2 |
| `PalabraOculta` | Guardar la palabra secreta y las letras descubiertas | `mostrar()`, `intentarLetra(char)`, `estaCompleta()` | #2, #3 |
| `DibujoAhorcado` | Contener los 7 estados del dibujo (de 0 a 6 fallos) | `dibujar(int fallos)` | #4 |
| `Partida` | Aplicar las reglas: contar fallos, límite de 6 y fin de partida | `jugarLetra(char)`, `haGanado()`, `haPerdido()`, `getFallos()` | #4, #5 |
| `JuegoConsola` | Leer y validar letras, mostrar el estado y los mensajes finales | `jugar()`, `leerLetra()`, `mostrarEstado()` | #3, #5 |
| `Main` | Punto de entrada de la aplicación | `main(String[] args)` | - |

## Relaciones

```
Main ──crea──> JuegoConsola ──usa──> Partida ──usa──> PalabraOculta
                    │
                    ├──usa──> DibujoAhorcado
                    └──usa──> Diccionario (obtiene la palabra de la partida)
```

## Flujo de una partida

1. `Main` crea un `JuegoConsola` y llama a `jugar()`.
2. `JuegoConsola` pide una palabra a `Diccionario` y crea una `Partida` con ella.
3. En cada turno se muestra el dibujo y la palabra con guiones, se lee una letra válida y se llama a `jugarLetra()`.
4. Si la letra está en la palabra, se descubre en todas sus posiciones; si no, se suma un fallo.
5. La partida termina cuando `haGanado()` o `haPerdido()` devuelven verdadero, y se muestra el mensaje final junto con la palabra.

## Decisiones

- Las palabras se guardan en mayúsculas y sin tildes. La entrada del jugador se convierte a mayúsculas.
- Solo se acepta un carácter alfabético por turno (A-Z o Ñ). Cualquier otra entrada se rechaza sin consumir intento.
- El máximo de fallos se define como constante (`MAX_FALLOS = 6`) en `Partida`.
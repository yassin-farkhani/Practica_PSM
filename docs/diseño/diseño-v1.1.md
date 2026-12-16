# Diseño de clases - Versión 1.1

## Alcance

Incluido en v1.1 (issues #6 a #9):
- Modo de competición entre dos jugadores al mejor de cinco partidas, con alternancia de roles (#6, #7).
- La palabra propuesta por un jugador no se muestra en pantalla (#6).
- Acumulación de resultados hasta determinar el ganador (#7).
- Una letra ya introducida no consume un nuevo intento (#8).
- Verificación de que el modo de un jugador de v1.0 sigue funcionando (#9).

## Criterio de diseño

Se mantiene la separación entre lógica y consola de v1.0. Las reglas de la competición se añaden en clases nuevas (`Jugador`, `Competicion`) y la partida individual (`Partida`) se reutiliza sin cambios en su interfaz principal, de modo que ambos modos comparten las mismas reglas de juego.

## Clases nuevas y modificadas

| Clase | Estado | Responsabilidad | Métodos principales | Issue |
|---|---|---|---|---|
| `ResultadoJugada` | Nueva (enum) | Resultado de introducir una letra: ACIERTO, FALLO o REPETIDA | - | #8 |
| `Partida` | Modificada | Registrar las letras ya usadas; una letra repetida no suma fallo | `jugarLetra(char)` devuelve `ResultadoJugada`, `getLetrasUsadas()` | #8 |
| `Jugador` | Nueva | Nombre del jugador y número de partidas ganadas | `getNombre()`, `getVictorias()`, `sumarVictoria()` | #6, #7 |
| `Competicion` | Nueva | Turnos al mejor de cinco: quién propone y quién adivina, alternancia de roles, marcador, fin anticipado y ganador | `getProponente()`, `getAdivinador()`, `registrarPartida(boolean)`, `haTerminado()`, `getGanador()` | #6, #7 |
| `JuegoConsola` | Modificada | Menú para elegir modo, lectura oculta de la palabra secreta, desarrollo de cada partida y marcador | `jugar()`, `jugarUnJugador()`, `jugarDosJugadores()`, `jugarPartida(Partida)`, `leerPalabraSecreta()` | #6, #7, #8 |
| `PalabraOculta`, `Diccionario`, `DibujoAhorcado`, `Main` | Sin cambios | - | - | - |

## Relaciones

```
Main ──> JuegoConsola ──usa──> Partida ──usa──> PalabraOculta
              │                    └──devuelve──> ResultadoJugada
              ├──usa──> Competicion ──contiene──> Jugador (x2)
              ├──usa──> DibujoAhorcado
              └──usa──> Diccionario (solo en modo un jugador)
```

## Flujo del modo de dos jugadores

1. Se piden los nombres de los dos jugadores y se crea la `Competicion`.
2. En cada partida, el proponente escribe la palabra sin que se muestre en pantalla y el adivinador juega con las reglas de v1.0.
3. Si el adivinador acierta la palabra, gana él la partida; si agota los 6 intentos, la gana el proponente.
4. Tras cada partida se muestra el marcador y se intercambian los roles.
5. La competición termina cuando un jugador llega a 3 victorias o se han jugado 5 partidas, y se anuncia el ganador.

## Decisiones

- La palabra secreta se lee con `Console.readPassword()` para que no se muestre. Si no hay consola disponible, se lee de forma normal y se desplaza la pantalla con líneas en blanco.
- La palabra propuesta debe tener al menos 3 caracteres y solo letras A-Z o Ñ, sin tildes, igual que las palabras del diccionario.
- Una letra repetida se avisa y no cambia ni los aciertos ni los fallos.
- Como cada partida da exactamente una victoria, con 5 partidas no puede haber empate.
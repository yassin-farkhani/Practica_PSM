# Pruebas de regresión - Versión 1.1

Comprobación de que las funciones de la versión 1.0 (modo de un jugador contra el sistema) siguen funcionando tras los cambios de la versión 1.1.

- Fecha de ejecución: 17/12/2026
- Versión probada: rama main tras la PR #20
- Compilación: `javac -encoding UTF-8 -d out src\ahorcado\*.java`
- Ejecución: `java -cp out ahorcado.Main`, opción 1 del menú
- Método: dos partidas con entrada automatizada (una de derrota y una de victoria) que recorren todos los casos. La lectura de la Ñ y el rechazo de entradas no válidas se comprobaron además de forma manual en la consola de Windows durante las pruebas de las issues #8 y #7.

## Casos de prueba

| ID | Función de v1.0 | Entrada utilizada | Resultado esperado | Resultado |
|---|---|---|---|---|
| R1 | Inicio de partida | Opción `1` | Dibujo vacío y la palabra del diccionario como guiones, uno por letra | OK (9 guiones para ORDENADOR, 10 para COMPILADOR) |
| R2 | Letra acertada | `O` en COMPILADOR | La letra aparece en todas sus posiciones y no suma fallo | OK (`C O _ _ _ _ _ _ O _`, 0 fallos) |
| R3 | Letra fallada | `X` en ORDENADOR | Suma un fallo y el dibujo avanza una parte | OK (de 2/6 a 3/6) |
| R4 | Entrada no válida | `ab`, `5` y línea vacía | Aviso y sin consumir intento | OK (3 avisos, fallos en 0/6) |
| R5 | Minúsculas | `z` | Se trata como `Z` | OK |
| R6 | Letra Ñ | `ñ` | Se acepta como letra válida | OK (fallo registrado como Ñ) |
| R7 | Victoria | C, O, M, P, I, L, A, D, R | Mensaje de victoria con la palabra y los fallos | OK (COMPILADOR con 0 fallos) |
| R8 | Derrota | Ñ, Z, X, Q, W, K | Dibujo completo, mensaje de derrota y palabra revelada | OK (6/6, se muestra ORDENADOR) |
| R9 | Letra repetida en modo 1 (v1.1) | `Z` después de `z` | Aviso de letra repetida y sin consumir intento | OK (fallos se mantienen en 2/6) |

## Resultado

Casos superados: 9 de 9.
Defectos encontrados: 0. El modo de un jugador mantiene el comportamiento de la versión 1.0 y además incorpora el tratamiento de letras repetidas de la #8.
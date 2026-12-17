# Medidas de tamaño - Versión 1.1

Herramienta: LOC Counter de Process Dashboard (pestaña Git), comparando HEAD con el commit f1f7220 (etiqueta v1.0).
Criterio: el mismo de v1.0. Solo código Java de producción (`src/ahorcado`), sin líneas en blanco, comentarios ni líneas que solo contienen llaves. Los archivos de documentación (.md, .pdf, .zip, .gitignore) que también aparecen en el informe de la herramienta no se cuentan.

## LOC

| Medida | Estimado | Real |
|---|---|---|
| LOC base (v1.0) | 132 | 132 |
| LOC eliminadas | - | 4 |
| LOC modificadas | - | 9 |
| LOC añadidas | - | 138 |
| LOC añadidas y modificadas | 120 | 147 |
| LOC totales | - | 266 |
| LOC de pruebas | - | N/A (no hay clases de prueba) |

Error de tamaño (añadidas y modificadas): (147 − 120) / 120 × 100 = +22,5 %.

| Archivo | Estado | Base | Eliminadas | Modificadas | Añadidas | Total |
|---|---|---|---|---|---|---|
| Competicion.java | Nuevo | 0 | 0 | 0 | 29 | 29 |
| DibujoAhorcado.java | Sin cambios | 17 | 0 | 0 | 0 | 17 |
| Diccionario.java | Sin cambios | 10 | 0 | 0 | 0 | 10 |
| JuegoConsola.java | Modificado | 46 | 4 | 5 | 80 | 122 |
| Jugador.java | Nuevo | 0 | 0 | 0 | 13 | 13 |
| Main.java | Sin cambios | 4 | 0 | 0 | 0 | 4 |
| PalabraOculta.java | Sin cambios | 30 | 0 | 0 | 0 | 30 |
| Partida.java | Modificado | 25 | 0 | 4 | 11 | 36 |
| ResultadoJugada.java | Nuevo | 0 | 0 | 0 | 5 | 5 |
| **Total** | | **132** | **4** | **9** | **138** | **266** |

## Clases (9: 8 clases y 1 enumerado)

Nuevas en v1.1: Competicion, Jugador y ResultadoJugada (enumerado). Se mantienen las 6 de v1.0: Diccionario, DibujoAhorcado, JuegoConsola, Main, PalabraOculta y Partida.

## Métodos y constructores (45)

| Clase | Métodos (en cursiva, nuevos en v1.1) |
|---|---|
| Competicion | *Competicion (constructor)*, *getProponente*, *getAdivinador*, *registrarPartida*, *haTerminado*, *getGanador*, *getMarcador*, *getPartidasJugadas* |
| Diccionario | palabraAleatoria |
| DibujoAhorcado | dibujar |
| JuegoConsola | crearEntrada, jugar, *leerModo*, *jugarUnJugador*, *jugarDosJugadores*, *mostrarGanador*, *jugarPartida*, mostrarResultado, mostrarEstado, *leerNombre*, *leerPalabraSecreta*, *leerOculto*, *leerLinea*, *esPalabraValida*, leerLetra, esLetraValida |
| Jugador | *Jugador (constructor)*, *getNombre*, *getVictorias*, *sumarVictoria* |
| Main | main |
| PalabraOculta | PalabraOculta (constructor), mostrar, intentarLetra, estaCompleta, getPalabra |
| Partida | Partida (constructor), jugarLetra (ahora devuelve ResultadoJugada), *getLetrasUsadas*, haGanado, haPerdido, haTerminado, getFallos, getPalabraMostrada, getPalabraSecreta |
| ResultadoJugada | - (enumerado con ACIERTO, FALLO y REPETIDA) |

Media: 266 LOC / 45 métodos = 5,9 LOC por método (umbral ≤ 20).

## Release

| Dato | Valor |
|---|---|
| Etiqueta | v1.1 |
| Commit | 09e2ba2 |
| Fecha de publicación | 17 de diciembre de 2026 |
| Enlace | https://github.com/yassin-farkhani/Practica_PSM/releases/tag/v1.1 |
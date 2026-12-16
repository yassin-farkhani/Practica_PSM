# Estimación de la versión 1.1

Estimación de v1.1 aplicando la hipótesis de mejora del informe intermedio: tamaño por componentes y conversión a tiempo con los datos reales de v1.0.

## Datos de referencia (v1.0)

| Medida | Valor |
|---|---|
| Esfuerzo real total | 106 min |
| Tamaño real | 132 LOC |
| Parte fija (Planning + Postmortem) | 18 + 17 = 35 min |
| Parte variable (Design + Code + Compile + Test) | 71 min |
| Esfuerzo variable por LOC | 71 / 132 = 0,54 min/LOC |
| Productividad global | 74,7 LOC/hora |

## Tamaño estimado por componente

Criterio de conteo: el mismo de v1.0 (LOC Counter de Process Dashboard, sin líneas en blanco, comentarios ni líneas que solo contienen llaves).

| Componente | Cambio previsto | LOC nuevas y modificadas |
|---|---|---|
| #8 Letras repetidas | Registro de letras usadas en `Partida`/`PalabraOculta`, distinción entre acierto, fallo y letra repetida, y aviso en `JuegoConsola` | 20 |
| #6 Roles y palabra oculta | Clase `Jugador`, lectura de la palabra sin mostrarla en pantalla, validación y alternancia de quién propone | 40 |
| #7 Mejor de cinco | Clase `Competicion` (marcador, máximo de 5 partidas, ganador y fin anticipado) y visualización del marcador | 45 |
| Menú de modo | Elección entre modo de un jugador (v1.0) y modo de dos jugadores; ajuste de `Main` | 15 |
| #9 Regresión | Lista de pruebas documentada, sin código nuevo | 0 |
| **Total** | | **120** |

## Conversión a esfuerzo

| Concepto | Cálculo | Minutos |
|---|---|---|
| Parte variable | 120 LOC × 0,54 min/LOC | 65 |
| Parte fija | Planning y Postmortem, como en v1.0 | 35 |
| Pruebas de regresión (#9) | Verificación de las funciones de v1.0 | 15 |
| **Total estimado** | | **115** |

Comprobación con la productividad global: 120 LOC / 74,7 LOC/h ≈ 96 min, más 15 min de regresión ≈ 111 min. Ambos métodos coinciden en torno a 115 minutos.

## Valores registrados en Process Dashboard

| Campo | Valor |
|---|---|
| Added and Modified (Plan) | 120 LOC |
| Base (Actual) | 132 LOC |
| Time In Phase - Total (Plan) | 115 min (1:55) |

## Criterio de comprobación de la hipótesis

Al cerrar v1.1 se calculará el error firmado del esfuerzo con la fórmula de NI-1: (real − estimado) / estimado × 100. La hipótesis se considerará confirmada si el error absoluto es igual o inferior al 25 %, es decir, si el esfuerzo real queda entre 86 y 144 minutos.
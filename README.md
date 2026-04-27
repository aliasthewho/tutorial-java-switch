# Pattern Matching in Java 21

## Objetivos

Al terminar, deberias poder:

- entender por que el `switch` clasico era limitado;
- usar `switch` con `enum` y `String`;
- escribir `switch expressions` con `->` y `yield`;
- aplicar type patterns dentro de `switch`;
- aprovechar jerarquias `sealed` para lograr `switch` exhaustivos;
- usar guardas con `when` para refinar patrones.

## Requisitos

- Java 21
- Maven 3.9+

Verifica el entorno con:

```bash
java -version
mvn -version
```

## Estructura del tutorial

Cada carpeta representa una leccion con un concepto puntual:

1. `classic`: `switch` clasico y riesgo de fall-through.
2. `enums`: `switch` con `enum` y `String`.
3. `switches`: `switch expressions` introducidas en Java 14 con JEP 361.
4. `patterns`: pattern matching en `switch`, finalizado en Java 21 con JEP 441.
5. `sealed`: `sealed types` y `record patterns` para `switch` exhaustivos en Java 21.
6. `guards`: guardas con `when` para discriminar casos mas finos.

## Como ejecutar

Corre todas las lecciones:

```bash
mvn -q compile exec:java -Dexec.mainClass=zwitch.App
```

Corre una leccion puntual:

```bash
mvn -q compile exec:java -Dexec.mainClass=zwitch.App -Dexec.args="03"
```

Lecciones disponibles:

- `01`: Classic switch
- `02`: Enum and String switch
- `03`: Switch expressions
- `04`: Type patterns
- `05`: Sealed types and exhaustive switch
- `06`: Guarded patterns
- `all`: ejecuta todo

## Ruta recomendada

Sigue este orden:

1. Empieza con `01` y `02` para ver el contexto historico.
2. Pasa a `03` para entender el cambio de modelo: de statement a expression.
3. Usa `04` para introducir pattern matching real dentro de `switch`.
4. Estudia `05` para ver exhaustividad con `sealed` y `record patterns`.
5. Cierra con `06` para usar guardas y refinar comportamiento.

## Ejercicios

### 01 - Classic switch

- Agrega un nuevo caso para `3`.
- Reproduce un bug de fall-through y luego eliminelo con `break`.

### 02 - Enum and String switch

- Agrega un nuevo valor a `TrafficLight`.
- Clasifica comandos de otra herramienta, por ejemplo `docker` o `kubectl`.

### 03 - Switch expressions

- Reescribe un `if/else` propio usando `switch` como expresion.
- Cambia `scheduleCodeFor` para producir un codigo distinto para domingo.

### 04 - Type patterns

- Agrega soporte para `Long`.
- Distingue entre cadenas vacias y no vacias.

### 05 - Sealed types

- Crea una nueva transaccion `Refund`.
- Observa como el compilador te obliga a actualizar el `switch`.

### 06 - Guarded patterns

- Agrega una regla para enteros mayores a `100`.
- Distingue cadenas con solo espacios de cadenas reales.

## Pruebas

Ejecuta:

```bash
mvn test
```

Las pruebas validan el comportamiento de cada leccion y ayudan a usar el repositorio como material de estudio seguro para refactorizar.

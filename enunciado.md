# Práctica de depuración: «Gestor de notas del módulo»

**Asignatura:** Entornos de Desarrollo · **Herramienta:** IntelliJ IDEA (Debugger)

## 1. Contexto

Un compañero ha escrito un programa para gestionar las notas de una clase, pero **no funciona correctamente**. El programa compila y se ejecuta sin lanzar errores, así que el compilador no te va a ayudar: los fallos son **errores lógicos** y solo los encontrarás **depurando** (breakpoints, ejecución paso a paso, ventana *Variables*, *Watches*, *Evaluate Expression*, breakpoints condicionales…).

> En el código hay **10 errores**. Tu misión es encontrarlos, entender por qué se producen y corregirlos.

## 2. ¿Qué hace el programa?

1. Pregunta cuántos alumnos hay en clase (entre **1 y 30**; si el valor es incorrecto, vuelve a preguntar).
2. Para **cada alumno** pide:
   - su nombre (una sola palabra),
   - la nota del **examen 1**, la del **examen 2** y la de **prácticas** (números **enteros entre 0 y 10**; si no es válida, vuelve a pedirla).
3. Calcula la **nota final ponderada**, redondeada a **2 decimales**:

   | Nota | Peso |
   |------|------|
   | Examen 1 | 35 % |
   | Examen 2 | 35 % |
   | Prácticas | 30 % |

4. Muestra la calificación de cada alumno:

   | Nota final | Calificación |
   |------------|--------------|
   | ≥ 9 | Sobresaliente |
   | ≥ 7 y < 9 | Notable |
   | ≥ 6 y < 7 | Bien |
   | ≥ 5 y < 6 | Aprobado |
   | < 5 | Suspenso |

5. Al terminar, muestra un **resumen de la clase**:
   - nota media,
   - desviación típica (raíz cuadrada de la varianza; varianza = media de los cuadrados − cuadrado de la media),
   - nota máxima (y quién la sacó),
   - nota mínima (y quién la sacó),
   - número y porcentaje de aprobados (nota final ≥ 5),
   - número de sobresalientes.

## 3. Cómo trabajar

1. Abre el proyecto en IntelliJ y ejecuta `Main.java` con los datos de ejemplo (apartado 4).
2. Compara la salida obtenida con la **salida esperada**. Todo lo que no coincida indica un error.
3. **No leas el código buscando el fallo «a ojo»**: pon *breakpoints*, avanza con *Step Over / Step Into* y vigila el valor de las variables.
4. Cada vez que encuentres un error:
   - anótalo en la tabla del apartado 5 (línea, variable implicada, valor que tenía y valor que debería tener),
   - corrígelo y vuelve a ejecutar.
5. Los errores se **enmascaran unos a otros**: es normal que al arreglar uno aparezcan síntomas de otro.

> 💡 **Pista general:** algunos errores solo se manifiestan con ciertos datos. Prueba valores límite (un 5 exacto, una nota de 15, un solo alumno…).

## 4. Datos de ejemplo y salida esperada

**Entrada** (pulsa Enter tras cada valor):

```
4
Ana
5
5
5
Luis
8
6
9
Marta
10
9
10
Pepe
3
4
2
```

**Salida esperada** (solo las líneas de resultados):

```
Ana -> Nota final: 5,00 (Aprobado)
Luis -> Nota final: 7,60 (Notable)
Marta -> Nota final: 9,65 (Sobresaliente)
Pepe -> Nota final: 3,05 (Suspenso)

=== RESUMEN DE LA CLASE ===
Nota media: 6,33
Desviación típica: 2,51
Nota máxima: 9,65 (Marta)
Nota mínima: 3,05 (Pepe)
Aprobados: 3 de 4 (75,0%)
Sobresalientes: 1
```

*(Según la configuración regional de tu equipo, los decimales pueden mostrarse con coma o con punto.)*

**Pruebas adicionales que debes hacer:**

- Introduce `0` o `31` como número de alumnos → debe volver a preguntar.
- Introduce una nota de `15` o `-3` → debe volver a pedirla.
- Ejecuta con **1 solo alumno** → debe procesarlo y mostrar el resumen.

## 5. Informe de errores encontrados

| Nº | Línea | Variable / expresión | Valor erróneo | Valor correcto | Corrección aplicada |
|----|-------|----------------------|---------------|----------------|---------------------|
| 1 | | | | | |
| 2 | | | | | |
| 3 | | | | | |
| 4 | | | | | |
| 5 | | | | | |
| 6 | | | | | |
| 7 | | | | | |
| 8 | | | | | |
| 9 | | | | | |
| 10 | | | | | |

## 6. Entrega

- `Main.java` corregido.
- Tabla del apartado 5 completada.
- Una captura de pantalla del *Debugger* en la que se vea al menos un error «cazado» (con la ventana *Variables* visible).

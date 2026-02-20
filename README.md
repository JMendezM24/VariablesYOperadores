# 📘 README.md

# Proyecto – Variables Y Operadores -- JAVA

---

## 1️⃣ Respuestas Teóricas

### ¿Para qué se utilizan los operadores lógicos en programación?

Los operadores lógicos se utilizan para combinar expresiones booleanas y tomar decisiones dentro de un programa.

Permiten evaluar múltiples condiciones al mismo tiempo y determinar si una acción debe ejecutarse o no.

Los principales operadores lógicos son:

- `&&` (AND): Devuelve verdadero si **ambas** condiciones son verdaderas.
- `||` (OR): Devuelve verdadero si **al menos una** condición es verdadera.
- `!` (NOT): Invierte el valor lógico de una condición.

Son fundamentales en estructuras de control como:

- `if`
- `while`
- `for`

Gracias a ellos se pueden construir decisiones complejas y controlar el flujo del programa.

---

### ¿Por qué es importante declarar correctamente el tipo de dato de una variable?

Declarar correctamente el tipo de dato es importante porque:

- Determina la cantidad de memoria que se utilizará.
- Define qué operaciones pueden realizarse con esa variable.
- Evita errores de compilación.
- Previene pérdida de información (por ejemplo, usar `int` cuando se necesitan decimales).
- Mejora la claridad y mantenimiento del código.

Por ejemplo, si se usa `int` en una división, el resultado eliminará los decimales, mientras que con `double` se conservarán.

Elegir el tipo correcto garantiza precisión, eficiencia y correcto funcionamiento del programa.

---

## 2️⃣ Justificación Técnica

### 📌 Clasificación de Edad

**Estructura utilizada:** `if - else if`

Se eligió `if-else if` porque se trabajan rangos de valores numéricos (intervalos de edad).  

La estructura `if-else if` permite evaluar condiciones relacionales como:

- menor que
- mayor que
- menor o igual que

La estructura `switch` no es adecuada para evaluar rangos, ya que está diseñada para valores exactos.

---

### 📌 Día de la Semana

**Estructura utilizada:** `switch`

Se utilizó `switch` porque:

- Se evalúan valores exactos (números del 1 al 7).
- Mejora la legibilidad del código.
- Es más ordenado que múltiples `if-else` cuando se comparan valores específicos.
- Facilita el mantenimiento si se agregan más casos.

En este escenario, `switch` es la opción más clara y eficiente.

---

### 📌 Verificación de Acceso

**Estructura utilizada:** `if - else`

Se utilizó `if-else` porque:

- Se requiere validar múltiples condiciones dependientes.
- Primero se verifica si el usuario existe.
- Luego se valida si la contraseña es correcta.
- Se comparan cadenas de texto utilizando el método `.equals()`.

La estructura `switch` no es adecuada para este caso porque no permite manejar fácilmente múltiples condiciones booleanas encadenadas.

El uso de `if-else` permite controlar el flujo de validación de forma clara y lógica.

---

Las decisiones técnicas fueron tomadas considerando legibilidad, eficiencia y adecuación al problema planteado.
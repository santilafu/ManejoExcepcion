# 🧠 Proyecto: ManejoExcepciones

## Descripción
Este proyecto forma parte de la **Unidad 1 – Acceso a Datos** y tiene como objetivo practicar el manejo de **excepciones en Java**.  
Se reutiliza el código del ejercicio anterior (copia de ficheros) para simular un error y luego resolverlo mediante una evaluación cruzada.

El proyecto consta de **dos versiones del mismo programa**:
- Una versión con error intencionado.
- Otra versión corregida tras analizar la excepción.

---

## Archivos principales

### 🔴 `CopiarFicherosError.java`
- Provoca una excepción al intentar copiar un archivo inexistente (`NoExiste.png`).
- Muestra un mensaje de error en consola indicando la causa.
- Permite observar el comportamiento del programa ante una `FileNotFoundException`.

### 🟢 `CopiarFicherosCorregido.java`
- Añade comprobaciones con `exists()` para evitar el fallo.
- Crea automáticamente la carpeta `Copias` si no existe.
- Gestiona las excepciones correctamente sin interrumpir la ejecución.

---

## Funcionamiento
1. Ejecutar `CopiarFicherosError.java` para provocar el error.
2. Observar el mensaje mostrado en la consola.
3. Ejecutar `CopiarFicherosCorregido.java` para ver la solución aplicada.

---

## Resultado esperado
- La primera versión lanza una excepción controlada (`FileNotFoundException`).
- La segunda versión detecta el error antes de que ocurra y muestra un aviso informativo.
- El programa finaliza correctamente sin detenerse de forma abrupta.

---

## Conclusión
Este proyecto demuestra la importancia del manejo de excepciones en Java y cómo mejorar la robustez de una aplicación mediante comprobaciones previas y bloques `try-catch`.

---

**Autor:** Santiago Lafuente Hernández ✍️

**Colaboración técnica:** Asistente IA para revisión y redacción del README.

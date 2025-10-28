/*
  Actividad 4 – Evaluación cruzada de errores
  Versión con error intencionado para generar una excepción.

  Se reutiliza la actividad anterior "CopiarFicheros" y se modifica
  la ruta del archivo de origen para que apunte a una imagen inexistente.
  Esto provoca una IOException al intentar abrir un fichero que no existe.
*/

import java.io.*;

public class CopiarFicherosError {

    public static void escribirMensaje() {
        File archivo = new File("Recursos/mensaje.txt");

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo, true))) {
            escritor.write("Ejercicio 4 - versión con error" + System.lineSeparator());
            System.out.println("Mensaje escrito correctamente en " + archivo.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public static void copiarFicheroImagen() {
        // Ruta incorrecta (provoca el error)
        File archivoOrigen = new File("Recursos/NoExiste.png");
        File carpetaDestino = new File("Recursos/Copias");
        File archivoDestino = new File(carpetaDestino, "Logo_copia.png");

        try (FileInputStream lectura = new FileInputStream(archivoOrigen);
             FileOutputStream escritura = new FileOutputStream(archivoDestino)) {

            byte[] buffer = new byte[1024];
            int bytesLeidos;

            while ((bytesLeidos = lectura.read(buffer)) != -1) {
                escritura.write(buffer, 0, bytesLeidos);
            }

            System.out.println("Copia realizada correctamente.");

        } catch (IOException e) {
            System.err.println("Error al copiar el archivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        escribirMensaje();
        copiarFicheroImagen();
        System.out.println("Programa finalizado (versión con error).");
    }
}

/*
  Actividad 4 – Evaluación cruzada de errores
  Versión corregida después del análisis de la excepción.

  Se añadió una comprobación con exists() para evitar errores al copiar,
  y se mantiene el flujo del programa controlado.
*/

import java.io.*;

public class CopiarFicherosCorregido {

    public static void escribirMensaje() {
        File archivo = new File("Recursos/mensaje.txt");

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo, true))) {
            escritor.write("Ejercicio 4 - versión corregida" + System.lineSeparator());
            System.out.println("Mensaje escrito correctamente en " + archivo.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public static void copiarFicheroImagen() {
        File archivoOrigen = new File("Recursos/Logo.png");
        File carpetaDestino = new File("Recursos/Copias");
        File archivoDestino = new File(carpetaDestino, "Logo_copia.png");

        // Comprobamos si la carpeta destino existe, si no la creamos
        if (!carpetaDestino.exists()) {
            carpetaDestino.mkdirs();
        }

        // Nueva verificación antes de copiar
        if (!archivoOrigen.exists()) {
            System.err.println("El archivo de origen no existe: " + archivoOrigen.getAbsolutePath());
            return;
        }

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
        System.out.println("Programa finalizado (versión corregida).");
    }
}

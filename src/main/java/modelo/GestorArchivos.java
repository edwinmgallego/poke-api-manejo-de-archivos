/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cript
 */
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

/**
 * ENSEÑA: Manejo de Archivos (Persistencia)
 * Esta clase se encarga de escribir en un archivo de texto.
 */
public class GestorArchivos {

    private final String NOMBRE_ARCHIVO = "historial_batallas.txt";

    /**
     * Guarda el nombre del ganador y la fecha en un archivo .txt
     * Usa 'true' en FileWriter para añadir al final del archivo (append).
     * @param nombreGanador El nombre del Pokémon que ganó.
     */
    public void guardarGanador(String nombreGanador) {
        // ENSEÑA: try-with-resources. Cierra automáticamente el archivo
        // aunque ocurra un error.
        try (FileWriter fw = new FileWriter(NOMBRE_ARCHIVO, true);
             PrintWriter out = new PrintWriter(fw)) {
            
            String fecha = LocalDateTime.now().toString();
            out.println("Ganador: " + nombreGanador + " | Fecha: " + fecha);
            System.out.println("Archivo guardado exitosamente.");

        } catch (IOException e) {
            // Un manejo de errores simple para la consola
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
}
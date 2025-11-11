/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cript
 */


/**
 * ENSEÑA: Clases Abstractas y Modificadores de Acceso (protected)
 * Un Personaje es una entidad base. No puede ser instanciada directamente.
 * Obliga a las clases hijas a implementar sus propios comportamientos.
 */
public abstract class Personaje {

    // 'protected' es visible para esta clase y sus clases hijas (como Pokemon)
    protected String nombre;

    public Personaje(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // ENSEÑA: Método Abstracto
    // No tiene cuerpo. Obliga a la clase hija (Pokemon) a definir CÓMO
    // obtiene su frase de victoria.
    public abstract String obtenerFraseVictoria();
}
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
 * ENSEÑA: Herencia (extends), Implementación (implements) y Encapsulamiento.
 * Esta clase hereda de Personaje e implementa las acciones de batalla.
 */
public class Pokemon extends Personaje implements AccionesPokemon {

    // ENSEÑA: Modificadores de Acceso (private)
    private int hp;
    private int ataque;
    private int defensa;
    private String imageUrl; // <-- CAMBIO: Nuevo campo para la imagen

    public Pokemon(String nombre, int hp, int ataque, int defensa, String imageUrl) {
        // Llama al constructor de la clase padre (Personaje)
        super(nombre); 
        this.hp = hp;
        this.ataque = ataque;
        this.defensa = defensa;
        this.imageUrl = imageUrl; // <-- CAMBIO: Asignar la URL
    }

    // --- Getters públicos para que la GUI pueda leer los datos ---
    @Override
    public int getHp() {
        return hp;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }
    
    // <-- CAMBIO: Nuevo getter para la URL de la imagen -->
    public String getImageUrl() {
        return imageUrl;
    }

    // --- Implementación de los métodos de la INTERFACE ---
    
    @Override
    public void atacar(Pokemon oponente) {
        System.out.println(this.nombre + " usa ataque básico contra " + oponente.getNombre() + "!");
        oponente.recibirDanio(this.ataque);
    }

    @Override
    public void recibirDanio(int danio) {
        // Fórmula simple de daño: daño del atacante menos defensa del defensor
        int danioReal = danio - this.defensa;
        
        // Asegurarse de que al menos haga 1 de daño
        if (danioReal <= 0) {
            danioReal = 1;
        }
        
        this.hp -= danioReal;
        
        // Evitar HP negativo
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    // --- Implementación del método ABSTRACTO de la clase padre ---

    @Override
    public String obtenerFraseVictoria() {
        // Lógica específica de esta clase
        return this.nombre.toUpperCase() + " ha ganado la batalla!";
    }
}
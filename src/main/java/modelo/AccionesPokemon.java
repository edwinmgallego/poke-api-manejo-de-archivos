/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/**
 *
 * @author cript
 */
/**
 * ENSEÑA: Interfaces
 * Define un "contrato" de acciones que un Pokémon debe poder realizar en una batalla.
 * Cualquier clase que 'implements' esta interfaz ESTÁ OBLIGADA a definir estos métodos.
 */
public interface AccionesPokemon {
    
    void atacar(Pokemon oponente);
    
    void recibirDanio(int danio);
    
    int getHp();
}

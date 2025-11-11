/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author cript
 */
import GUI.VentanaPrincipal;
import modelo.GestorArchivos;
import modelo.Pokemon;

/**
 * ENSEÑA: El rol del Controlador en MVC
 * Es el "intermediario". La Vista lo llama, y él decide qué
 * hacer (llamar a la API, actualizar el Modelo, etc.).
 */
public class ControladorJuego {

    // Referencias a las otras partes de la aplicación
    private VentanaPrincipal vista;
    private PokeAPICliente api;
    private GestorArchivos gestor;

    // Estado del juego (parte del modelo)
    private Pokemon p1;
    private Pokemon p2;

    public ControladorJuego(VentanaPrincipal vista, PokeAPICliente api, GestorArchivos gestor) {
        this.vista = vista;
        this.api = api;
        this.gestor = gestor;
    }

    /**
     * La Vista llama a este método cuando se presiona "Buscar".
     */
    public void buscarPokemon(int jugador, String nombre) {
        Pokemon p = api.buscarPokemon(nombre);
        if (p != null) {
            if (jugador == 1) {
                this.p1 = p;
            } else {
                this.p2 = p;
            }
            // Le dice a la vista que se actualice
            vista.actualizarPokemonUI(jugador, p);
            vista.actualizarLog("¡" + p.getNombre() + " ha sido encontrado!");
        } else {
            vista.mostrarMensaje("No se pudo encontrar a '" + nombre + "'.");
        }
    }

    /**
     * La Vista llama a este método cuando se presiona "Atacar".
     */
    public void atacar(int atacante) {
        if (p1 == null || p2 == null) {
            vista.mostrarMensaje("Debes buscar dos Pokémon antes de atacar.");
            return;
        }

        Pokemon ganador = null;
        
        // Lógica de ataque
        if (atacante == 1) {
            p1.atacar(p2);
            vista.actualizarLog(p1.getNombre() + " ataca. HP de " + p2.getNombre() + ": " + p2.getHp());
            if (p2.getHp() == 0) ganador = p1;
        } else {
            p2.atacar(p1);
            vista.actualizarLog(p2.getNombre() + " ataca. HP de " + p1.getNombre() + ": " + p1.getHp());
            if (p1.getHp() == 0) ganador = p2;
        }

        // Actualizar la GUI con los nuevos HP
        vista.actualizarPokemonUI(1, p1);
        vista.actualizarPokemonUI(2, p2);
        
        // Comprobar si hay un ganador
        if (ganador != null) {
            // USA EL MÉTODO ABSTRACTO
            String fraseVictoria = ganador.obtenerFraseVictoria(); 
            vista.mostrarMensaje(fraseVictoria);
            vista.deshabilitarBotonesBatalla();
            
            // USA LA PERSISTENCIA DE ARCHIVOS
            gestor.guardarGanador(ganador.getNombre()); 
        }
    }
}

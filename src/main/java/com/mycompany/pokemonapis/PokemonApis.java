/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pokemonapis;

/**
 *
 * @author cript
 */
import javax.swing.SwingUtilities;
import GUI.VentanaPrincipal;
import Controlador.ControladorJuego;
import Controlador.PokeAPICliente;
import modelo.GestorArchivos;
public class PokemonApis {

   public static void main(String[] args) {
        // Es una buena práctica iniciar las GUI de Swing en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            
            // 1. Crear la Vista
            VentanaPrincipal vista = new VentanaPrincipal();
            
            // 2. Crear los componentes del Modelo y Controlador
            GestorArchivos gestor = new GestorArchivos();
            PokeAPICliente api = new PokeAPICliente();
            
            // 3. Crear el Controlador y pasarle las otras partes
            ControladorJuego controlador = new ControladorJuego(vista, api, gestor);
            
            // 4. "Conectar" la Vista con el Controlador
            vista.setControlador(controlador);
            
            // 5. Hacer visible la aplicación
            vista.setVisible(true);
        });
    }
}

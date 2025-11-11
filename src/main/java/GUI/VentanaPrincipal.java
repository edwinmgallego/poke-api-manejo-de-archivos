/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

/**
 *
 * @author cript
 */
import Controlador.ControladorJuego;
import javax.swing.*;
import java.awt.*;
import modelo.Pokemon; // Importa el modelo para mostrar sus datos
import javax.swing.ImageIcon;
import java.net.URL;
import javax.imageio.ImageIO;
import java.awt.Image;


/**
 * ENSEÑA: La Vista en MVC (con Java Swing)
 */
public class VentanaPrincipal extends JFrame {

    private ControladorJuego controlador; // Referencia al controlador

    // Componentes de la GUI
    private JTextField txtPokemon1, txtPokemon2;
    private JButton btnBuscar1, btnBuscar2, btnAtacar1, btnAtacar2;
    private JLabel lblInfoP1, lblInfoP2;
    private JTextArea logBatalla;

    public VentanaPrincipal() {
        // Configuración básica de la ventana
        setTitle("Batalla Pokémon - MVC");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);

        // --- Panel de Búsqueda (Norte) ---
        JPanel panelBusqueda = new JPanel(new FlowLayout());
        txtPokemon1 = new JTextField("pikachu", 10);
        btnBuscar1 = new JButton("Buscar P1");
        txtPokemon2 = new JTextField("charmander", 10);
        btnBuscar2 = new JButton("Buscar P2");
        panelBusqueda.add(new JLabel("P1:"));
        panelBusqueda.add(txtPokemon1);
        panelBusqueda.add(btnBuscar1);
        panelBusqueda.add(new JLabel("P2:"));
        panelBusqueda.add(txtPokemon2);
        panelBusqueda.add(btnBuscar2);

        // --- Panel de Batalla (Centro) ---
        JPanel panelBatalla = new JPanel(new GridLayout(1, 3, 10, 10));
        
        // <-- CAMBIO: Texto inicial y alineación -->
        lblInfoP1 = new JLabel("Esperando P1...", SwingConstants.CENTER);
        lblInfoP1.setVerticalTextPosition(SwingConstants.BOTTOM);
        lblInfoP1.setHorizontalTextPosition(SwingConstants.CENTER);
        lblInfoP1.setBorder(BorderFactory.createTitledBorder("Jugador 1"));
        
        lblInfoP2 = new JLabel("Esperando P2...", SwingConstants.CENTER);
        lblInfoP2.setVerticalTextPosition(SwingConstants.BOTTOM);
        lblInfoP2.setHorizontalTextPosition(SwingConstants.CENTER);
        lblInfoP2.setBorder(BorderFactory.createTitledBorder("Jugador 2"));

        JPanel panelBotonesAtaque = new JPanel(new GridLayout(2, 1, 5, 5));
        btnAtacar1 = new JButton("P1 Ataca >>");
        btnAtacar2 = new JButton("<< P2 Ataca");
        panelBotonesAtaque.add(btnAtacar1);
        panelBotonesAtaque.add(btnAtacar2);
        
        panelBatalla.add(lblInfoP1);
        panelBatalla.add(panelBotonesAtaque);
        panelBatalla.add(lblInfoP2);

        // --- Log de Batalla (Sur) ---
        logBatalla = new JTextArea(10, 50);
        logBatalla.setEditable(false);
        JScrollPane scrollLog = new JScrollPane(logBatalla);
        scrollLog.setBorder(BorderFactory.createTitledBorder("Log de Batalla"));

        // Añadir paneles a la ventana
        add(panelBusqueda, BorderLayout.NORTH);
        add(panelBatalla, BorderLayout.CENTER);
        add(scrollLog, BorderLayout.SOUTH);

        // --- Conectar Botones con el Controlador (usando lambdas) ---
        btnBuscar1.addActionListener(e -> controlador.buscarPokemon(1, txtPokemon1.getText()));
        btnBuscar2.addActionListener(e -> controlador.buscarPokemon(2, txtPokemon2.getText()));
        btnAtacar1.addActionListener(e -> controlador.atacar(1));
        btnAtacar2.addActionListener(e -> controlador.atacar(2));
    }

    // --- Métodos que el Controlador usa para actualizar la Vista ---

    public void setControlador(ControladorJuego controlador) {
        this.controlador = controlador;
    }

    // <-- CAMBIO: Método `actualizarPokemonUI` completamente modificado -->
    /**
     * El Controlador llama a esto para mostrar información E IMAGEN del Pokémon.
     */
    public void actualizarPokemonUI(int jugador, Pokemon p) {
        // 1. Crear el texto de stats
        String info = String.format(
            "<html><div style='text-align: center;'>" +
            "<b>%s</b><br>" +
            "HP: %d<br>" +
            "Ataque: %d<br>" +
            "Defensa: %d" +
            "</div></html>",
            p.getNombre().toUpperCase(), p.getHp(), p.getAtaque(), p.getDefensa()
        );

        // 2. Cargar la imagen desde la URL
        ImageIcon icon = null;
        if (p.getImageUrl() != null && !p.getImageUrl().isEmpty()) {
            try {
                // Descargar la imagen
                URL imageUrl = new URL(p.getImageUrl());
                Image image = ImageIO.read(imageUrl);
                
                // Redimensionar la imagen para que quepa
                Image resizedImage = image.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
                icon = new ImageIcon(resizedImage);
            } catch (Exception e) {
                System.err.println("Error al cargar imagen: " + e.getMessage());
                // Si falla, 'icon' sigue siendo null y no se mostrará imagen
            }
        }

        // 3. Asignar al JLabel correcto
        JLabel targetLabel = (jugador == 1) ? lblInfoP1 : lblInfoP2;
        targetLabel.setText(info);
        targetLabel.setIcon(icon);
    }

    public void actualizarLog(String mensaje) {
        logBatalla.append(mensaje + "\n");
        logBatalla.setCaretPosition(logBatalla.getDocument().getLength());
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void deshabilitarBotonesBatalla() {
        btnAtacar1.setEnabled(false);
        btnAtacar2.setEnabled(false);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author cript
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import modelo.Pokemon;
/**
 * ENSEÑA: Consumo de API (Networking)
 */
public class PokeAPICliente {

    private final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";

    public Pokemon buscarPokemon(String nombre) {
        String nombreLimpio = nombre.toLowerCase().trim();
        String urlString = BASE_URL + nombreLimpio;

        try {
            URL url = new URL(urlString);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            int status = con.getResponseCode();
            if (status != 200) {
                System.err.println("Error: No se encontró el Pokémon: " + nombre);
                return null;
            }

            // Leer la respuesta JSON
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();
            con.disconnect();

            String json = content.toString();
            
            // Parseo manual
            String nombreReal = parseJsonValue(json, "name");
            int hp = parseStat(json, "hp");
            int ataque = parseStat(json, "attack");
            int defensa = parseStat(json, "defense");
            
            // <-- CAMBIO: Parsear la URL de la imagen -->
            String imageUrl = parseSpriteUrl(json);

            // <-- CAMBIO: Pasar la URL al constructor -->
            return new Pokemon(nombreReal, hp, ataque, defensa, imageUrl);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Helper para parsear el "base_stat" de una estadística específica
    private int parseStat(String json, String statName) {
        try {
            String searchKey = "\"stat\":{\"name\":\"" + statName + "\"";
            int statIndex = json.indexOf(searchKey);
            String baseStatKey = "\"base_stat\":";
            int valueIndex = json.indexOf(baseStatKey, statIndex) + baseStatKey.length();
            int endIndex = json.indexOf(",", valueIndex);
            String value = json.substring(valueIndex, endIndex).trim();
            return Integer.parseInt(value);
        } catch (Exception e) {
            System.err.println("Error parseando stat: " + statName);
            return 50; // Retorna un valor por defecto
        }
    }
    
    // Helper para parsear un valor de texto simple (como el nombre)
    private String parseJsonValue(String json, String key) {
         try {
            String searchKey = "\"" + key + "\":\"";
            int keyIndex = json.indexOf(searchKey) + searchKey.length();
            int endIndex = json.indexOf("\"", keyIndex);
            return json.substring(keyIndex, endIndex);
        } catch (Exception e) {
             System.err.println("Error parseando key: " + key);
             return "error";
         }
    }
    
    // <-- CAMBIO: Nuevo método helper para parsear la URL del sprite -->
    /**
     * Busca la clave "front_default" en el JSON y devuelve su valor (la URL).
     */
    private String parseSpriteUrl(String json) {
        try {
            // Buscamos la clave exacta "front_default": "..." (con el espacio)
            String searchKey = "\"front_default\": \""; 
            int keyIndex = json.indexOf(searchKey);
            
            if (keyIndex == -1) {
                 // Intentar sin espacio por si acaso
                searchKey = "\"front_default\":\"";
                keyIndex = json.indexOf(searchKey);
            }
            
            keyIndex += searchKey.length();
            
            int endIndex = json.indexOf("\"", keyIndex);
            return json.substring(keyIndex, endIndex);
        } catch (Exception e) {
             System.err.println("Error parseando sprite URL");
             return null; // Devuelve null si no puede encontrar la imagen
         }
    }
}
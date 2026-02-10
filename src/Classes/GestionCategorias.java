/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;
import java.util.*;

/**
 *
 * @author usuario
 */
public class GestionCategorias {
    private static final Map<String, List<String>> categorias = new HashMap<>();

    static {
        categorias.put("INSULATED TERMINALS", Arrays.asList(
            "OJAL ROJO 5/32", "OJAL ROJO 3/16", "OJAL ROJO 1/4", "OJAL AZUL 5/32", "OJAL AZUL 3/16", "OJAL AZUL 1/4", "OJAL AZUL 5/16", "OJAL AZUL 3/8",
            "OJAL AMARILLO 3/16", "OJAL AMARILLO 1/4", "OJAL AMARILLO 5/16", "OJAL AMARILLO 3/8", "OJAL AMARILLO 1/2", "UÑA AZUL 5/32", "UÑA AZUL 3/16", "UÑA AZUL 1/4",
            "UÑA AMARILLA 3/16", "UÑA AMARILLA 1/4", "PIN ROJO", "PIN AZUL", "PIN AMARILLO", "HEMBRA ROJA 1/8", "HEMBRA ROJA 5/32", "HEMBRA ROJA STANDARD", 
            "HEMBRA AZUL 1/8", "HEMBRA AZUL 5/32", "HEMBRA AZUL STANDARD", "HEMBRA AMARILLA STANDARD", "MACHO ROJO", "MACHO AZUL", "MACHO AMARILLO",
            "HEMBRA ROJA PVC", "HEMBRA AZUL PVC", "HEMBRA AMARILLA PVC", "NYLON HEMBRA ROJO", "NYLON HEMBRA AZUL", "NYLON HEMBRA AMARILLA",
            "MACHO NYLON ROJO", "MACHO NYLON AZUL", "MACHO NYLON AMARILLO", "EMPALME ROJO", "EMPALME AZUL", "EMPALME AMARILLO", "CIEGO GRIS",
            "CIEGO AZUL", "CIEGO NARANJA", "CIEGO AMARILLO", "CIEGO ROJO", "CONECTOR FINAL CE-2", "CONECTOR FINAL CE-5", "MACHO ESPIGA ROJO",
            "MACHO ESPIGA AZUL", "MACHO ESPIGA AMARILLO", "ESPIGA ROJA", "ESPIGA AZUL", "ESPIGA AMARILLA", "MORDELON ROJO", "MORDELON AZUL",
            "MORDELON AMARILLO", "MANGUITO AMARILLO", "MANGUITO ROJO", "MANGUITO AZUL", "MANGUITO GRIS", "MANGUITO NEGRO", "MANGUITO MARFIL",
            "MANGUITO VERDE", "MANGUITO MARRON"
        ));
        
        categorias.put("CABLE TIES", Arrays.asList(
            "NEGRO 2.5X100MM", "BLANCO 2.5X100MM", "NEGRO 3.6X150MM", "BLANCO 3.6X150MM", "NEGRO 4.8X200MM", "BLANCO 4.8X200MM", "NEGRO 4.8X250MM", "BLANCO 4.8X250MM",
            "NEGRO 4.8X300MM", "BLANCO 4.8X300MM", "NEGRO 4.8X380MM", "BLANCO 4.8X380MM", "NEGRO 4.8X400MM", "BLANCO 4.8X400MM", "NEGRO 7.6X300MM", "BLANCO 7.6X300MM",
            "NEGRO 7.6X380MM", "BLANCO 7.6X380MM", "NEGRO 7.6X400MM", "BLANCO 7.6X400MM", "NEGRO 7.6X450MM", "BLANCO 7.6X450MM", "NEGRO 7.6X500MM", "BLANCO 7.6X500MM",
            "NEGRO 7.6X550MM", "CINTILLO MARCADOR 100MM", "CINTILLO MARCADOR 200MM", "PORTACINTILLO 20X20", "PORTACINTILLO 25X25", "PORTACINTILLO 30X30"
        ));
        
        categorias.put("NYLON CABLE GLAND", Arrays.asList(
            "PG07", "PG09", "PG11", "PG13.5", "PG16", "PG19", "PG21", "PG25", "PG29", "PG36", "PG42", "PG48", "PG63"
        ));
        
        categorias.put("BRASS CABLE GLAND", Arrays.asList(
            "PG07", "PG09", "PG11", "PG13.5", "PG16", "PG19", "PG21", "PG25", "PG29", "PG36", "PG42", "PG48"
        ));
        
        categorias.put("PE BLACK CORRUGATE FLEXIBLE(SPLIT MODEL)", Arrays.asList(
            "1/4"
        ));
    }

    public static List<String> obtenerNombresPorCategoria(String categoria) {
        return categorias.getOrDefault(categoria, Collections.emptyList());
    }
}
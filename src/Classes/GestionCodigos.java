/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author usuario
 */
public class GestionCodigos {
    private static final Map<String, String> productos = new HashMap<>();

    static {
        productos.put("OJAL ROJO 5/32", "IT_1100");
        productos.put("OJAL ROJO 3/16", "IT_1101");
        productos.put("OJAL ROJO 1/4", "IT_1102");
        productos.put("OJAL AZUL 5/32", "IT_1103");
        productos.put("OJAL AZUL 3/16", "IT_1104");
        productos.put("OJAL AZUL 1/4", "IT_1105");
        productos.put("OJAL AZUL 5/16", "IT_1106");
        productos.put("OJAL AZUL 3/8", "IT_1107");
        productos.put("OJAL AMARILLO 3/16", "IT_1108");
        productos.put("OJAL AMARILLO 1/4", "IT_1109");
        productos.put("OJAL AMARILLO 5/16", "IT_1110");
        productos.put("OJAL AMARILLO 3/8", "IT_1111");
        productos.put("OJAL AMARILLO 1/2", "IT_1112");
        productos.put("UÑA AZUL 5/32", "IT_1113");
        productos.put("UÑA AZUL 3/16", "IT_1114");
        productos.put("UÑA AZUL 1/4", "IT_1115");
        productos.put("UÑA AMARILLA 3/16", "IT_1116");
        productos.put("UÑA AMARILLA 1/4", "IT_1117");
        productos.put("PIN ROJO", "IT_1118");
        productos.put("PIN AZUL", "IT_1119");
        productos.put("PIN AMARILLO", "IT_1120");
        productos.put("HEMBRA ROJA 1/8", "IT_1121");
        productos.put("HEMBRA ROJA 5/32", "IT_1122");
        productos.put("HEMBRA ROJA STANDARD", "IT_1123");
        productos.put("HEMBRA AZUL 1/8", "IT_1124");
        productos.put("HEMBRA AZUL 5/32", "IT_1125");
        productos.put("HEMBRA AZUL STANDARD", "IT_1126");
        productos.put("HEMBRA AMARILLA STANDARD", "IT_1127");
        productos.put("MACHO ROJO", "IT_1128");
        productos.put("MACHO AZUL", "IT_1129");
        productos.put("MACHO AMARILLO", "IT_1130");
        productos.put("HEMBRA ROJA PVC", "IT_1131");
	productos.put("HEMBRA AZUL PVC", "IT_1132");
	productos.put("HEMBRA AMARILLA PVC", "IT_1133");
	productos.put("NYLON HEMBRA ROJO", "IT_1134");
	productos.put("NYLON HEMBRA AZUL", "IT_1135");
	productos.put("NYLON HEMBRA AMARILLA", "IT_1136");
	productos.put("MACHO NYLON ROJO", "IT_1137");
	productos.put("MACHO NYLON AZUL", "IT_1138");
	productos.put("MACHO NYLON AMARILLO", "IT_1139");
	productos.put("EMPALME ROJO", "IT_1140");
	productos.put("EMPALME AZUL", "IT_1141");
	productos.put("EMPALME AMARILLO", "IT_1142");
	productos.put("CIEGO GRIS", "IT_1143");
	productos.put("CIEGO AZUL", "IT_1144");
	productos.put("CIEGO NARANJA", "IT_1145");
	productos.put("CIEGO AMARILLO", "IT_1146");
	productos.put("CIEGO ROJO", "IT_1147");
	productos.put("CONECTOR FINAL CE-2", "IT_1148");
	productos.put("CONECTOR FINAL CE-5", "IT_1149");
	productos.put("MACHO ESPIGA ROJO", "IT_1150");
	productos.put("MACHO ESPIGA AZUL", "IT_1151");
	productos.put("MACHO ESPIGA AMARILLO", "IT_1152");
	productos.put("ESPIGA ROJA", "IT_1153");
	productos.put("ESPIGA AZUL", "IT_1154");
	productos.put("ESPIGA AMARILLA", "IT_1155");
	productos.put("MORDELON ROJO", "IT_1156");
	productos.put("MORDELON AZUL" , "IT_1157");
	productos.put("MORDELON AMARILLO", "IT_1158");
	productos.put("MANGUITO AMARILLO", "IT_1159");
	productos.put("MANGUITO ROJO", "IT_1160");
	productos.put("MANGUITO AZUL", "IT_1161");
	productos.put("MANGUITO GRIS", "IT_1162");
	productos.put("MANGUITO NEGRO", "IT_1163");
	productos.put("MANGUITO MARFIL", "IT_1164");
	productos.put("MANGUITO VERDE", "IT_1165");
	productos.put("MANGUITO MARRON", "IT_1166");
	productos.put("NEGRO 2.5X100MM", "CT_1200");
	productos.put("BLANCO 2.5X100MM", "CT_1201");
	productos.put("NEGRO 3.6X150MM", "CT_1202");
	productos.put("BLANCO 3.6X150MM", "CT_1203");
	productos.put("NEGRO 4.8X200MM", "CT_1204");
	productos.put("BLANCO 4.8X200MM", "CT_1205");
	productos.put("NEGRO 4.8X250MM", "CT_1206");
	productos.put("BLANCO 4.8X250MM", "CT_1207");
	productos.put("NEGRO 4.8X300MM", "CT_1208");
	productos.put("BLANCO 4.8X300MM", "CT_1209");
	productos.put("NEGRO 4.8X380MM", "CT_1210");
	productos.put("BLANCO 4.8X380MM", "CT_1211");
	productos.put("NEGRO 4.8X400MM", "CT_1212");
	productos.put("BLANCO 4.8X400MM", "CT_1213");
	productos.put("NEGRO 7.6X300MM", "CT_1214");
	productos.put("BLANCO 7.6X300MM", "CT_1215");
	productos.put("NEGRO 7.6X380MM", "CT_1216");
	productos.put("BLANCO 7.6X380MM", "CT_1217");
	productos.put("NEGRO 7.6X400MM", "CT_1218");
	productos.put("BLANCO 7.6X400MM", "CT_1219");
	productos.put("NEGRO 7.6X450MM", "CT_1220");
	productos.put("BLANCO 7.6X450MM", "CT_1221");
	productos.put("NEGRO 7.6X500MM", "CT_1222");
	productos.put("BLANCO 7.6X500MM", "CT_1223");
	productos.put("NEGRO 7.6X550MM", "CT_1224");
	productos.put("CINTILLO MARCADOR 100MM", "CT_1225");
	productos.put("CINTILLO MARCADOR 200MM", "CT_1226");
	productos.put("PORTACINTILLO 20X20", "CT_1227");
	productos.put("PORTACINTILLO 25X25", "CT_1228");
	productos.put("PORTACINTILLO 30X30", "CT_1229");
	productos.put("PG07", "NCG_1300");
	productos.put("PG09", "NCG_1301");
	productos.put("PG11", "NCG_1302");
	productos.put("PG13.5", "NCG_1303");
	productos.put("PG16", "NCG_1304");
	productos.put("PG19", "NCG_1305");
	productos.put("PG21", "NCG_1306");
	productos.put("PG25", "NCG_1307");
	productos.put("PG29", "NCG_1308");
	productos.put("PG36", "NCG_1309");
	productos.put("PG42", "NCG_1310");
	productos.put("PG48", "NCG_1311");
	productos.put("PG63", "NCG_1312");
	productos.put("PG07", "BCG_1400");
	productos.put("PG09", "BCG_1401");
	productos.put("PG11", "BCG_1402");
	productos.put("PG13.5", "BCG_1403");
	productos.put("PG16", "BCG_1404");
	productos.put("PG19", "BCG_1405");
	productos.put("PG21", "BCG_1406");
	productos.put("PG25", "BCG_1407");
	productos.put("PG29", "BCG_1408");
	productos.put("PG36", "BCG_1409");
	productos.put("PG42", "BCG_1410");
	productos.put("PG48", "BCG_1411");
	productos.put("1/4", "PBCF_1500");
    }

    public static String obtenerCodigo(String nombreProducto) {
        return productos.getOrDefault(nombreProducto, "Código no encontrado");
    }
}

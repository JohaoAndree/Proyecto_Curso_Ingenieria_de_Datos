/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;
import GUI.VentanaAcceso;
import javax.swing.SwingUtilities;

/**
 *
 * @author usuario
 */
public class GUI_Proyecto_Ing_De_Datos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VentanaAcceso().setVisible(true);
            }
        });
    }
    
}

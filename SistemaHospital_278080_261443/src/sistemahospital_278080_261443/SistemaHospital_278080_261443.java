/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemahospital_278080_261443;

import interfazUsuario.FrmHospital;
import javax.swing.SwingUtilities;

/**
 *
 * @author anhedonico
 */
public class SistemaHospital_278080_261443 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FrmHospital ventana = new FrmHospital();
            ventana.setVisible(true);
        });
    }
}

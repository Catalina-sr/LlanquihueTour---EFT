package cl.duoc.llanquihuetour.ui;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
           VentanaPrincipal ventana = new VentanaPrincipal();
           ventana.setVisible(true);
        });

    }
}




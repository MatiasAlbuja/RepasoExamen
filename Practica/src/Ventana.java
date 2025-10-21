import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel Principal;
    private JLabel lblFuncion;
    private JComboBox cbmFuncion;
    private JTextArea txtInformacion;
    private JButton btnMostrar;
    private JTextArea txtSegundaCola;
    private JButton btnSeleccion;
    ColaRobot nuevaCola = new ColaRobot();
    ColaRobot cola = new ColaRobot();

    public Ventana() {
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                cola.encolar();
                txtInformacion.append(cola.cola.toString());

                cola.ataque();
                txtInformacion.append(cola.cola.toString());
            }
        });
        btnSeleccion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String funcion = cbmFuncion.getSelectedItem().toString();
                String robotsfiltrados = nuevaCola.colaNueva(funcion);
                txtSegundaCola.setText(robotsfiltrados);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}

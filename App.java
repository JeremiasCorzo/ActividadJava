import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

//Nombre y Apellido: Jeremias Nahuel Corzo
//Programacion IV
//UnLar - Sede Chamical

// AQUÍ CAMBIAMOS A "App" PARA QUE COINCIDA CON EL ARCHIVO
public class App { 
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Saludador - Programacion IV");
        ventana.setSize(400, 200);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        JLabel etiqueta = new JLabel("Tu nombre:");
        JLabel estudiante = new JLabel("Jeremias Corzo - Programación IV");
        JTextField cajaTexto = new JTextField(15);
        JButton boton = new JButton("¡Saludar!");

        boton.addActionListener(e -> {
            String texto = cajaTexto.getText();
            JOptionPane.showMessageDialog(ventana, "¡Hola, " + texto + "!");
        });

        panel.add(etiqueta);
        panel.add(cajaTexto);
        panel.add(estudiante);
        panel.add(boton);

        ventana.add(panel);
        ventana.setVisible(true);
    }
}
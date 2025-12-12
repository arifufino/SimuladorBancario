package Tareas.SimuladorBancario;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Simulador {
    protected JPanel panel1;
    private JTextField textField1;
    private JPasswordField passwordField1;
    private JButton INGRESARButton;


    public Simulador() {
        INGRESARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = textField1.getText().trim();
                String contraseña = new String(passwordField1.getPassword());

                if (usuario.equals("cliente123") && contraseña.equals("clave456")) {

                    JFrame frameLogin = (JFrame) SwingUtilities.getWindowAncestor(panel1);
                    frameLogin.dispose();


                    JFrame framePrincipal = new JFrame("Simulador Bancario - Operaciones");
                    framePrincipal.setContentPane(new OPERACIONES().panel1);
                    framePrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    framePrincipal.setSize(400,400);
                    framePrincipal.pack();
                    framePrincipal.setLocationRelativeTo(null);
                    framePrincipal.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(panel1,
                            "Usuario o contraseña incorrectos",
                            "Error de Acceso",
                            JOptionPane.ERROR_MESSAGE);

                    textField1.setText("");
                    passwordField1.setText("");
                    textField1.requestFocus();
                }
            }
        });
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            JFrame frame = new JFrame("Simulador Bancario - Login");
            frame.setContentPane(new Simulador().panel1);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 *
 * @author UCF20429
 */
public class Login extends JFrame {

    // Componentes
    private JLabel lblTitulo;
    private JLabel lblUsuario;
    private JLabel lblPassword;

    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    private JButton btnIngresar;
    private JButton btnLimpiar;
    private JButton btnSalir;

    public Login() {
        iniciarComponentes();
    }

    private void iniciarComponentes() {

        // Configuración del JFrame
        setTitle("Sistema Minimarket - Login");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Título
        lblTitulo = new JLabel("INICIO DE SESIÓN");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setBounds(105, 20, 220, 30);

        // Usuario
        lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50, 80, 80, 25);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(140, 80, 200, 25);

        // Contraseña
        lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(50, 120, 90, 25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(140, 120, 200, 25);

        // Botones
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(35, 190, 100, 35);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(150, 190, 100, 35);

        btnSalir = new JButton("Salir");
        btnSalir.setBounds(265, 190, 100, 35);

        // Eventos
        btnIngresar.addActionListener(e -> ingresar());

        btnLimpiar.addActionListener(e -> limpiar());

        btnSalir.addActionListener(e -> salir());

        // Agregar componentes
        panel.add(lblTitulo);
        panel.add(lblUsuario);
        panel.add(txtUsuario);
        panel.add(lblPassword);
        panel.add(txtPassword);
        panel.add(btnIngresar);
        panel.add(btnLimpiar);
        panel.add(btnSalir);

        add(panel);
    }

    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        String password = String.valueOf(txtPassword.getPassword()).trim();

        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el usuario");
            txtUsuario.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la contraseña");
            txtPassword.requestFocus();
            return;
        }

        controlador.ControladorUsuario controlador = new controlador.ControladorUsuario();

        if (controlador.validarLogin(usuario, password)) {

            JOptionPane.showMessageDialog(this, "Bienvenido al sistema");

            Principal principal = new Principal();
            principal.setVisible(true);

            dispose();

        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }

    private void limpiar() {
        txtUsuario.setText("");
        txtPassword.setText("");
        txtUsuario.requestFocus();

    }

    private void salir() {
        int op = JOptionPane.showConfirmDialog(
                this,
                "¿Desea salir del sistema?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (op == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}

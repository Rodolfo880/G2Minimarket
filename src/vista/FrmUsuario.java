/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorUsuario;
import controlador.ControladorEmpleado;
import modelo.Usuario;
import modelo.Empleado;
import java.util.List;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UCF20429
 */
public class FrmUsuario extends JInternalFrame{
    private ControladorUsuario controlador = new ControladorUsuario();
    private ControladorEmpleado controladorEmpleado = new ControladorEmpleado();
    private List<Empleado> listaEmpleados;

    private JLabel lblTitulo, lblIdUsuario, lblEmpleado, lblUsuario;
    private JLabel lblPassword, lblRol, lblEstado;

    private JTextField txtIdUsuario, txtUsuario;
    private JPasswordField txtPassword;

    private JComboBox<String> cboEmpleado, cboRol, cboEstado;

    private JButton btnRegistrar, btnActualizar, btnEliminar, btnBuscar;
    private JButton btnListar, btnLimpiar;

    private JTable tablaUsuario;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;

    public FrmUsuario() {
        iniciarComponentes();
        cargarEmpleados();
        listar();
    }

    private void iniciarComponentes() {

        setTitle("Gestión de Usuarios");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE USUARIOS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(310, 15, 300, 30);

        lblIdUsuario = new JLabel("ID Usuario:");
        lblIdUsuario.setBounds(40, 80, 120, 25);
        txtIdUsuario = new JTextField();
        txtIdUsuario.setBounds(160, 80, 170, 25);

        lblEmpleado = new JLabel("Empleado:");
        lblEmpleado.setBounds(380, 80, 120, 25);
        cboEmpleado = new JComboBox<>();
        cboEmpleado.addItem("Seleccione");
        cboEmpleado.setBounds(500, 80, 260, 25);

        lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(40, 125, 120, 25);
        txtUsuario = new JTextField();
        txtUsuario.setBounds(160, 125, 170, 25);

        lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(380, 125, 120, 25);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(500, 125, 170, 25);

        lblRol = new JLabel("Rol:");
        lblRol.setBounds(40, 170, 120, 25);
        cboRol = new JComboBox<>();
        cboRol.addItem("Administrador");
        cboRol.addItem("Cajero");
        cboRol.addItem("Almacenero");
        cboRol.setBounds(160, 170, 170, 25);

        lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(380, 170, 120, 25);
        cboEstado = new JComboBox<>();
        cboEstado.addItem("Activo");
        cboEstado.addItem("Inactivo");
        cboEstado.setBounds(500, 170, 170, 25);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(100, 230, 110, 30);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(220, 230, 110, 30);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(340, 230, 110, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(460, 230, 110, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(580, 230, 90, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(680, 230, 100, 30);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID Usuario");
        modeloTabla.addColumn("Empleado");
        modeloTabla.addColumn("Usuario");
        modeloTabla.addColumn("Rol");
        modeloTabla.addColumn("Estado");

        tablaUsuario = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaUsuario);
        scrollTabla.setBounds(40, 300, 800, 190);

        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblIdUsuario);
        panel.add(txtIdUsuario);
        panel.add(lblEmpleado);
        panel.add(cboEmpleado);
        panel.add(lblUsuario);
        panel.add(txtUsuario);
        panel.add(lblPassword);
        panel.add(txtPassword);
        panel.add(lblRol);
        panel.add(cboRol);
        panel.add(lblEstado);
        panel.add(cboEstado);

        panel.add(btnRegistrar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnLimpiar);

        panel.add(scrollTabla);

        add(panel);
    }

    private void cargarEmpleados() {
        cboEmpleado.removeAllItems();
        listaEmpleados = controladorEmpleado.listarEmpleados();

        for (Empleado emp : listaEmpleados) {
            cboEmpleado.addItem(emp.getNombre() + " " + emp.getApPaterno());
        }
    }

    private Empleado obtenerEmpleadoSeleccionado() {
        int index = cboEmpleado.getSelectedIndex();

        if (index >= 0 && listaEmpleados != null && index < listaEmpleados.size()) {
            return listaEmpleados.get(index);
        }
        return null;
    }

    private Usuario leerDatos() {
        Usuario usu = new Usuario();

        usu.setEmpleado(obtenerEmpleadoSeleccionado());
        usu.setNombreUsuario(txtUsuario.getText().trim());
        usu.setContrasena(String.valueOf(txtPassword.getPassword()).trim());
        usu.setRol(cboRol.getSelectedItem().toString());
        usu.setEstado(cboEstado.getSelectedItem().toString().equals("Activo"));

        return usu;
    }

    private void registrar() {
        if (!validarCampos()) {
            return;
        }
        Usuario usu = leerDatos();

        if (usu.getEmpleado() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            return;
        }

        if (usu.getNombreUsuario().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el usuario");
            return;
        }

        if (usu.getContrasena().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la contraseña");
            return;
        }

        if (controlador.registrarUsuario(usu)) {
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente");
            listar();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar el usuario");
        }    
    }

    private void actualizar() {
        if (!validarCampos()) {
            return;
        }
    
        if (txtIdUsuario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero un usuario");
            return;
        }

        Usuario usu = leerDatos();
            usu.setIdUsuario(Integer.parseInt(txtIdUsuario.getText().trim()));

        if (controlador.actualizarUsuario(usu)) {
            JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente");
            listar();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el usuario");
        }
    }

    private void eliminar() {
        if (txtIdUsuario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero un usuario");
            return;
        }

        int op = JOptionPane.showConfirmDialog(this, "¿Desea eliminar este usuario?");

        if (op == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtIdUsuario.getText().trim());

            if (controlador.eliminarUsuario(id)) {
                JOptionPane.showMessageDialog(this, "Usuario eliminado");
                listar();
                limpiar();
            }
        }
    }


    //Validaciones para r y a
    private boolean validarCampos() {
        if (cboEmpleado.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            cboEmpleado.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtUsuario.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre de usuario");
            txtUsuario.requestFocus();
            return false;
        }

        if (txtUsuario.getText().trim().length() < 4) {
            JOptionPane.showMessageDialog(this,
                "El usuario debe tener al menos 4 caracteres");
            txtUsuario.requestFocus();
            return false;
        }

        String password = String.valueOf(txtPassword.getPassword()).trim();

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la contraseña");
            txtPassword.requestFocus();
            return false;
        }

        if (password.length() < 4) {
            JOptionPane.showMessageDialog(this,
                "La contraseña debe tener al menos 4 caracteres");
            txtPassword.requestFocus();
            return false;
        }

        if (cboRol.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione el rol");
            cboRol.requestFocus();
            return false;
        }

        if (cboEstado.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione el estado");
            cboEstado.requestFocus();
            return false;
        }
        return true;
    }
    
    private void buscar() {
        String usuario = txtUsuario.getText().trim();

        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el usuario");
            return;
        }

        Usuario usu = controlador.buscarPorUsuario(usuario);

        if (usu != null) {
            txtIdUsuario.setText(String.valueOf(usu.getIdUsuario()));
            txtUsuario.setText(usu.getNombreUsuario());
            txtPassword.setText(usu.getContrasena());
            cboRol.setSelectedItem(usu.getRol());
            cboEstado.setSelectedItem(usu.isEstado() ? "Activo" : "Inactivo");

            if (usu.getEmpleado() != null) {
                cboEmpleado.setSelectedItem(
                usu.getEmpleado().getNombre() + " " + usu.getEmpleado().getApPaterno()
                );
            }

        } else {
            JOptionPane.showMessageDialog(this, "Usuario no encontrado");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);

        List<Usuario> lista = controlador.listarUsuarios();

        for (Usuario usu : lista) {
            modeloTabla.addRow(new Object[]{
            usu.getIdUsuario(),
            usu.getEmpleado().getNombre() + " " + usu.getEmpleado().getApPaterno(),
            usu.getNombreUsuario(),
            usu.getRol(),
            usu.isEstado() ? "Activo" : "Inactivo"
            });
        }
    }

    private void limpiar() {
        txtIdUsuario.setText("");
        txtUsuario.setText("");
        txtPassword.setText("");

        if (cboEmpleado.getItemCount() > 0) {
            cboEmpleado.setSelectedIndex(0);
        }

        cboRol.setSelectedIndex(0);
        cboEstado.setSelectedIndex(0);
        txtUsuario.requestFocus();
    }
}

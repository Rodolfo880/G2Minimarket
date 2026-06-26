/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorCliente;
import java.awt.Color;
import java.awt.Font;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;

/**
 *
 * @author UCF20429
 */
public class FrmCliente extends JInternalFrame {

    private final ControladorCliente controlador;
    private final SimpleDateFormat formato;

    private JPanel panel;

    private JLabel lblTitulo;
    private JLabel lblId;
    private JLabel lblTipoDocumento;
    private JLabel lblNumeroDocumento;
    private JLabel lblNombre;
    private JLabel lblApPaterno;
    private JLabel lblApMaterno;
    private JLabel lblFechaNacimiento;
    private JLabel lblSexo;
    private JLabel lblTelefono;
    private JLabel lblCorreo;
    private JLabel lblDireccion;
    private JLabel lblPuntos;

    private JTextField txtId;
    private JTextField txtNumeroDocumento;
    private JTextField txtNombre;
    private JTextField txtApPaterno;
    private JTextField txtApMaterno;
    private JTextField txtFechaNacimiento;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JTextField txtDireccion;
    private JTextField txtPuntos;

    private JComboBox<String> cboTipoDocumento;
    private JComboBox<String> cboSexo;

    private JButton btnRegistrar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnListar;
    private JButton btnLimpiar;

    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;
    private JScrollPane scroll;

    public FrmCliente() {

        controlador = new ControladorCliente();
        formato = new SimpleDateFormat("dd/MM/yyyy");

        initComponents();

        listar();
    }

    private void initComponents() {

        setTitle("Gestión de Clientes");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE CLIENTES");
        lblTitulo.setFont(new Font("Arial",Font.BOLD,22));
        lblTitulo.setBounds(380,20,350,30);

        lblId = new JLabel("ID");
        lblId.setBounds(30,70,100,25);

        txtId = new JTextField();
        txtId.setBounds(150,70,100,25);
        txtId.setEditable(false);

        lblTipoDocumento = new JLabel("Tipo Documento");
        lblTipoDocumento.setBounds(280,70,120,25);

        cboTipoDocumento = new JComboBox<>();
        cboTipoDocumento.addItem("DNI");
        cboTipoDocumento.addItem("Carnet");
        cboTipoDocumento.addItem("Pasaporte");
        cboTipoDocumento.setBounds(410,70,140,25);

        lblNumeroDocumento = new JLabel("N° Documento");
        lblNumeroDocumento.setBounds(590,70,120,25);

        txtNumeroDocumento = new JTextField();
        txtNumeroDocumento.setBounds(710,70,180,25);

        lblNombre = new JLabel("Nombre");
        lblNombre.setBounds(30,110,100,25);

        txtNombre = new JTextField();
        txtNombre.setBounds(150,110,200,25);

        lblApPaterno = new JLabel("Apellido Paterno");
        lblApPaterno.setBounds(390,110,120,25);

        txtApPaterno = new JTextField();
        txtApPaterno.setBounds(520,110,180,25);

        lblApMaterno = new JLabel("Apellido Materno");
        lblApMaterno.setBounds(730,110,120,25);

        txtApMaterno = new JTextField();
        txtApMaterno.setBounds(860,110,180,25);

        lblFechaNacimiento = new JLabel("Fecha Nacimiento");
        lblFechaNacimiento.setBounds(30,150,120,25);

        txtFechaNacimiento = new JTextField();
        txtFechaNacimiento.setBounds(150,150,180,25);

        lblSexo = new JLabel("Sexo");
        lblSexo.setBounds(370,150,100,25);

        cboSexo = new JComboBox<>();
        cboSexo.addItem("Masculino");
        cboSexo.addItem("Femenino");
        cboSexo.setBounds(430,150,140,25);

        lblTelefono = new JLabel("Teléfono");
        lblTelefono.setBounds(610,150,100,25);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(700,150,180,25);

        lblCorreo = new JLabel("Correo");
        lblCorreo.setBounds(30,190,100,25);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(150,190,280,25);

        lblDireccion = new JLabel("Dirección");
        lblDireccion.setBounds(460,190,100,25);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(540,190,420,25);

        lblPuntos = new JLabel("Puntos");
        lblPuntos.setBounds(30,230,100,25);

        txtPuntos = new JTextField();
        txtPuntos.setBounds(150,230,120,25);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(320,230,110,30);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(440,230,110,30);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(560,230,110,30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(680,230,110,30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(800,230,90,30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(900,230,100,30);

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Documento");
        modeloTabla.addColumn("Número");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Apellido P.");
        modeloTabla.addColumn("Apellido M.");
        modeloTabla.addColumn("Teléfono");
        modeloTabla.addColumn("Correo");
        modeloTabla.addColumn("Puntos");

        
        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());
        
        
        tablaClientes = new JTable(modeloTabla);

        scroll = new JScrollPane(tablaClientes);
        scroll.setBounds(30,290,1020,300);

        panel.add(lblTitulo);

        panel.add(lblId);
        panel.add(txtId);

        panel.add(lblTipoDocumento);
        panel.add(cboTipoDocumento);

        panel.add(lblNumeroDocumento);
        panel.add(txtNumeroDocumento);

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblApPaterno);
        panel.add(txtApPaterno);

        panel.add(lblApMaterno);
        panel.add(txtApMaterno);

        panel.add(lblFechaNacimiento);
        panel.add(txtFechaNacimiento);

        panel.add(lblSexo);
        panel.add(cboSexo);

        panel.add(lblTelefono);
        panel.add(txtTelefono);

        panel.add(lblCorreo);
        panel.add(txtCorreo);

        panel.add(lblDireccion);
        panel.add(txtDireccion);

        panel.add(lblPuntos);
        panel.add(txtPuntos);

        panel.add(btnRegistrar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnLimpiar);

        panel.add(scroll);

        add(panel);
    }
    
    //
    private Cliente leerDatos() throws Exception {

        Cliente cli = new Cliente();

        cli.setTipoDocumento(cboTipoDocumento.getSelectedItem().toString());
        cli.setNroDocumento(txtNumeroDocumento.getText().trim());
        cli.setNombre(txtNombre.getText().trim());
        cli.setApPaterno(txtApPaterno.getText().trim());
        cli.setApMaterno(txtApMaterno.getText().trim());

        if (!txtFechaNacimiento.getText().trim().isEmpty()) {
            cli.setFechaNacimiento(formato.parse(txtFechaNacimiento.getText().trim()));
        }

        cli.setSexo(cboSexo.getSelectedItem().toString());
        cli.setTelefono(txtTelefono.getText().trim());
        cli.setCorreo(txtCorreo.getText().trim());
        cli.setDireccion(txtDireccion.getText().trim());
        cli.setEstado(true);
    
        if (txtPuntos.getText().trim().isEmpty()) {
            cli.setPuntosAcumulados(0);
        } else {
            cli.setPuntosAcumulados(Integer.parseInt(txtPuntos.getText().trim()));
        }

        return cli;
    }

    private void registrar() {
        try {
            if (!validarCampos()) {
                return;
            }
            Cliente cli = leerDatos();
        
            if (controlador.registrarCliente(cli)) {
                JOptionPane.showMessageDialog(this, "Cliente registrado correctamente");
                listar();
                limpiar();
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo registrar el cliente");
                }
            } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: revise los datos ingresados");
        }
    }

    private void actualizar() {
        try {
            if (!validarCampos()) {
                return;
            }
            
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Busque primero un cliente");
                return;
            }

            Cliente cli = leerDatos();
            cli.setIdPersona(Integer.parseInt(txtId.getText().trim()));

            if (controlador.actualizarCliente(cli)) {
                JOptionPane.showMessageDialog(this, "Cliente actualizado correctamente");
                listar();
                limpiar();
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo actualizar el cliente");
                }
            } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: revise los datos ingresados");
        }
    }
    
    //Validaciones para btn registrar y actualizar

    private boolean validarCampos() {

    if (Validaciones.estaVacio(txtNumeroDocumento.getText())) {
        JOptionPane.showMessageDialog(this, "Ingrese el número de documento");
        txtNumeroDocumento.requestFocus();
        return false;
    }

    if (cboTipoDocumento.getSelectedItem().toString().equals("DNI")
            && !Validaciones.dniValido(txtNumeroDocumento.getText().trim())) {
        JOptionPane.showMessageDialog(this, "El DNI debe tener 8 dígitos");
        txtNumeroDocumento.requestFocus();
        return false;
    }

    if (Validaciones.estaVacio(txtNombre.getText())) {
        JOptionPane.showMessageDialog(this, "Ingrese el nombre");
        txtNombre.requestFocus();
        return false;
    }

    if (!Validaciones.soloLetras(txtNombre.getText().trim())) {
        JOptionPane.showMessageDialog(this, "El nombre solo debe contener letras");
        txtNombre.requestFocus();
        return false;
    }

    if (Validaciones.estaVacio(txtApPaterno.getText())) {
        JOptionPane.showMessageDialog(this, "Ingrese el apellido paterno");
        txtApPaterno.requestFocus();
        return false;
    }

    if (!Validaciones.soloLetras(txtApPaterno.getText().trim())) {
        JOptionPane.showMessageDialog(this, "El apellido paterno solo debe contener letras");
        txtApPaterno.requestFocus();
        return false;
    }

    if (Validaciones.estaVacio(txtApMaterno.getText())) {
        JOptionPane.showMessageDialog(this, "Ingrese el apellido materno");
        txtApMaterno.requestFocus();
        return false;
    }

    if (!Validaciones.soloLetras(txtApMaterno.getText().trim())) {
        JOptionPane.showMessageDialog(this, "El apellido materno solo debe contener letras");
        txtApMaterno.requestFocus();
        return false;
    }

    if (Validaciones.estaVacio(txtFechaNacimiento.getText())) {
        JOptionPane.showMessageDialog(this, "Ingrese la fecha de nacimiento");
        txtFechaNacimiento.requestFocus();
        return false;
    }

    if (!Validaciones.fechaValida(txtFechaNacimiento.getText().trim())) {
        JOptionPane.showMessageDialog(this, "La fecha debe tener formato dd/MM/yyyy");
        txtFechaNacimiento.requestFocus();
        return false;
    }

    if (Validaciones.estaVacio(txtTelefono.getText())) {
        JOptionPane.showMessageDialog(this, "Ingrese el teléfono");
        txtTelefono.requestFocus();
        return false;
    }

    if (!Validaciones.telefonoValido(txtTelefono.getText().trim())) {
        JOptionPane.showMessageDialog(this, "El teléfono debe tener 9 dígitos");
        txtTelefono.requestFocus();
        return false;
    }

    if (Validaciones.estaVacio(txtCorreo.getText())) {
        JOptionPane.showMessageDialog(this, "Ingrese el correo");
        txtCorreo.requestFocus();
        return false;
    }

    if (!Validaciones.correoValido(txtCorreo.getText().trim())) {
        JOptionPane.showMessageDialog(this, "Ingrese un correo válido");
        txtCorreo.requestFocus();
        return false;
    }

    if (Validaciones.estaVacio(txtDireccion.getText())) {
        JOptionPane.showMessageDialog(this, "Ingrese la dirección");
        txtDireccion.requestFocus();
        return false;
    }

    if (!Validaciones.estaVacio(txtPuntos.getText())
            && !Validaciones.enteroValido(txtPuntos.getText().trim())) {
        JOptionPane.showMessageDialog(this, "Los puntos deben ser numéricos");
        txtPuntos.requestFocus();
        return false;
    }
    return true;
    }

    private void eliminar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero un cliente");
            return;
        }

        int op = JOptionPane.showConfirmDialog(
                this,
                "¿Desea eliminar este cliente?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (op == JOptionPane.YES_OPTION) {
            int idPersona = Integer.parseInt(txtId.getText().trim());

            if (controlador.eliminarCliente(idPersona)) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el cliente");
            }
        }
    }

    private void buscar() {
        String documento = txtNumeroDocumento.getText().trim();
    
        if (documento.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el número de documento");
            txtNumeroDocumento.requestFocus();
            return;
        }

        Cliente cli = controlador.buscarPorDocumento(documento);

        if (cli != null) {
            txtId.setText(String.valueOf(cli.getIdPersona()));
            cboTipoDocumento.setSelectedItem(cli.getTipoDocumento());
            txtNumeroDocumento.setText(cli.getNroDocumento());
            txtNombre.setText(cli.getNombre());
            txtApPaterno.setText(cli.getApPaterno());
            txtApMaterno.setText(cli.getApMaterno());
    
            if (cli.getFechaNacimiento() != null) {
                txtFechaNacimiento.setText(formato.format(cli.getFechaNacimiento()));
            }

            cboSexo.setSelectedItem(cli.getSexo());
            txtTelefono.setText(cli.getTelefono());
            txtCorreo.setText(cli.getCorreo());
            txtDireccion.setText(cli.getDireccion());
            txtPuntos.setText(String.valueOf(cli.getPuntosAcumulados()));

            } else {
                JOptionPane.showMessageDialog(this, "Cliente no encontrado");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);
        List<Cliente> lista = controlador.listarClientes();
        for (Cliente cli : lista) {
            modeloTabla.addRow(new Object[]{
            cli.getIdPersona(),
            cli.getTipoDocumento(),
            cli.getNroDocumento(),
            cli.getNombre(),
            cli.getApPaterno(),
            cli.getApMaterno(),
            cli.getTelefono(),
            cli.getCorreo(),
            cli.getPuntosAcumulados()
            });
        }
    }
    
    private void limpiar() {
        txtId.setText("");
        txtNumeroDocumento.setText("");
        txtNombre.setText("");
        txtApPaterno.setText("");
        txtApMaterno.setText("");
        txtFechaNacimiento.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtPuntos.setText("");
   
        cboTipoDocumento.setSelectedIndex(0);
        cboSexo.setSelectedIndex(0);
        txtNumeroDocumento.requestFocus();
    }
}
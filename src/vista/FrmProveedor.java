/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorProveedor;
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
import modelo.Proveedor;

/**
 *
 * @author UCF20429
 */
public class FrmProveedor extends JInternalFrame {
    private ControladorProveedor controlador;
    private SimpleDateFormat formato;

    private JPanel panel;

    private JLabel lblTitulo,lblId,lblTipoDoc,lblDocumento;
    private JLabel lblNombre,lblApPaterno,lblApMaterno;
    private JLabel lblFecha,lblSexo,lblTelefono,lblCorreo,lblDireccion;
    private JLabel lblRuc,lblRazonSocial,lblContacto;

    private JTextField txtId;
    private JTextField txtDocumento;
    private JTextField txtNombre;
    private JTextField txtApPaterno;
    private JTextField txtApMaterno;
    private JTextField txtFechaNacimiento;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JTextField txtDireccion;

    private JTextField txtRuc;
    private JTextField txtRazonSocial;
    private JTextField txtContacto;

    private JComboBox<String> cboTipoDocumento;
    private JComboBox<String> cboSexo;

    private JButton btnRegistrar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnBuscar;
    private JButton btnListar;
    private JButton btnLimpiar;

    private JTable tablaProveedor;
    private DefaultTableModel modeloTabla;
    private JScrollPane scroll;

    public FrmProveedor(){

        controlador=new ControladorProveedor();
        formato=new SimpleDateFormat("dd/MM/yyyy");

        initComponents();

        listar();

    }

    private void initComponents(){

        setTitle("Gestión de Proveedores");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        panel=new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo=new JLabel("GESTIÓN DE PROVEEDORES");
        lblTitulo.setFont(new Font("Arial",Font.BOLD,22));
        lblTitulo.setBounds(340,20,420,30);

        lblId=new JLabel("ID");
        lblId.setBounds(30,70,100,25);
        txtId=new JTextField();
        txtId.setBounds(150,70,100,25);
        txtId.setEditable(false);

        lblTipoDoc=new JLabel("Tipo Documento");
        lblTipoDoc.setBounds(280,70,120,25);

        cboTipoDocumento=new JComboBox<>();
        cboTipoDocumento.addItem("DNI");
        cboTipoDocumento.addItem("Carnet");
        cboTipoDocumento.addItem("Pasaporte");
        cboTipoDocumento.setBounds(410,70,150,25);

        lblDocumento=new JLabel("Documento");
        lblDocumento.setBounds(600,70,100,25);

        txtDocumento=new JTextField();
        txtDocumento.setBounds(700,70,180,25);

        lblNombre=new JLabel("Nombre");
        lblNombre.setBounds(30,110,100,25);

        txtNombre=new JTextField();
        txtNombre.setBounds(150,110,180,25);

        lblApPaterno=new JLabel("Apellido P.");
        lblApPaterno.setBounds(360,110,100,25);

        txtApPaterno=new JTextField();
        txtApPaterno.setBounds(460,110,180,25);

        lblApMaterno=new JLabel("Apellido M.");
        lblApMaterno.setBounds(680,110,100,25);

        txtApMaterno=new JTextField();
        txtApMaterno.setBounds(780,110,180,25);

        lblFecha=new JLabel("Fecha Nacimiento");
        lblFecha.setBounds(30,150,120,25);

        txtFechaNacimiento=new JTextField();
        txtFechaNacimiento.setBounds(150,150,180,25);

        lblSexo=new JLabel("Sexo");
        lblSexo.setBounds(360,150,100,25);

        cboSexo=new JComboBox<>();
        cboSexo.addItem("Masculino");
        cboSexo.addItem("Femenino");
        cboSexo.setBounds(460,150,150,25);

        lblTelefono=new JLabel("Teléfono");
        lblTelefono.setBounds(650,150,100,25);

        txtTelefono=new JTextField();
        txtTelefono.setBounds(740,150,180,25);

        lblCorreo=new JLabel("Correo");
        lblCorreo.setBounds(30,190,100,25);

        txtCorreo=new JTextField();
        txtCorreo.setBounds(150,190,250,25);

        lblDireccion=new JLabel("Dirección");
        lblDireccion.setBounds(430,190,100,25);

        txtDireccion=new JTextField();
        txtDireccion.setBounds(520,190,420,25);

        lblRuc=new JLabel("RUC");
        lblRuc.setBounds(30,230,100,25);

        txtRuc=new JTextField();
        txtRuc.setBounds(150,230,180,25);

        lblRazonSocial=new JLabel("Razón Social");
        lblRazonSocial.setBounds(360,230,100,25);

        txtRazonSocial=new JTextField();
        txtRazonSocial.setBounds(460,230,250,25);

        lblContacto=new JLabel("Contacto");
        lblContacto.setBounds(740,230,100,25);

        txtContacto=new JTextField();
        txtContacto.setBounds(820,230,180,25);

        btnRegistrar=new JButton("Registrar");
        btnActualizar=new JButton("Actualizar");
        btnEliminar=new JButton("Eliminar");
        btnBuscar=new JButton("Buscar");
        btnListar=new JButton("Listar");
        btnLimpiar=new JButton("Limpiar");

        btnRegistrar.setBounds(220,280,110,30);
        btnActualizar.setBounds(340,280,110,30);
        btnEliminar.setBounds(460,280,110,30);
        btnBuscar.setBounds(580,280,110,30);
        btnListar.setBounds(700,280,90,30);
        btnLimpiar.setBounds(800,280,100,30);

        modeloTabla=new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Documento");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("RUC");
        modeloTabla.addColumn("Razón Social");
        modeloTabla.addColumn("Contacto");
        modeloTabla.addColumn("Teléfono");

        tablaProveedor=new JTable(modeloTabla);

        scroll=new JScrollPane(tablaProveedor);
        scroll.setBounds(30,340,1020,240);

        btnRegistrar.addActionListener(e->registrar());
        btnActualizar.addActionListener(e->actualizar());
        btnEliminar.addActionListener(e->eliminar());
        btnBuscar.addActionListener(e->buscar());
        btnListar.addActionListener(e->listar());
        btnLimpiar.addActionListener(e->limpiar());

        panel.add(lblTitulo);

        panel.add(lblId);
        panel.add(txtId);

        panel.add(lblTipoDoc);
        panel.add(cboTipoDocumento);

        panel.add(lblDocumento);
        panel.add(txtDocumento);

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblApPaterno);
        panel.add(txtApPaterno);

        panel.add(lblApMaterno);
        panel.add(txtApMaterno);

        panel.add(lblFecha);
        panel.add(txtFechaNacimiento);

        panel.add(lblSexo);
        panel.add(cboSexo);

        panel.add(lblTelefono);
        panel.add(txtTelefono);

        panel.add(lblCorreo);
        panel.add(txtCorreo);

        panel.add(lblDireccion);
        panel.add(txtDireccion);

        panel.add(lblRuc);
        panel.add(txtRuc);

        panel.add(lblRazonSocial);
        panel.add(txtRazonSocial);

        panel.add(lblContacto);
        panel.add(txtContacto);

        panel.add(btnRegistrar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnLimpiar);

        panel.add(scroll);

        add(panel);
    }
    
    private Proveedor leerDatos() throws Exception {
        Proveedor pro = new Proveedor();

        pro.setTipoDocumento(cboTipoDocumento.getSelectedItem().toString());
        pro.setNroDocumento(txtDocumento.getText().trim());
        pro.setNombre(txtNombre.getText().trim());
        pro.setApPaterno(txtApPaterno.getText().trim());
        pro.setApMaterno(txtApMaterno.getText().trim());

        if (!txtFechaNacimiento.getText().trim().isEmpty()) {
            pro.setFechaNacimiento(formato.parse(txtFechaNacimiento.getText().trim()));
        }

        pro.setSexo(cboSexo.getSelectedItem().toString());
        pro.setTelefono(txtTelefono.getText().trim());
        pro.setCorreo(txtCorreo.getText().trim());
        pro.setDireccion(txtDireccion.getText().trim());

        pro.setEstado(true);

        pro.setRuc(txtRuc.getText().trim());
        pro.setRazonSocial(txtRazonSocial.getText().trim());
        pro.setContacto(txtContacto.getText().trim());
    
        return pro;

    }
    
    private void registrar() {
        try {
            if (!validarCampos()) {
                return;
            }
        
            Proveedor pro = leerDatos();

            if (controlador.registrarProveedor(pro)) {

                JOptionPane.showMessageDialog(this,
                    "Proveedor registrado correctamente.");

                listar();
                limpiar();

            } else {

                JOptionPane.showMessageDialog(this,
                    "No se pudo registrar el proveedor.");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                "Error: revise los datos.");

        }

    }
    
    private void actualizar() {
        try {
            if (!validarCampos()) {
                return; 
            }
            if (txtId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Busque primero un proveedor.");

                return;
            }

            Proveedor pro = leerDatos();

            pro.setIdPersona(Integer.parseInt(txtId.getText()));

            if (controlador.actualizarProveedor(pro)) {

                JOptionPane.showMessageDialog(this,
                    "Proveedor actualizado.");

                listar();
                limpiar();

            } else {

                JOptionPane.showMessageDialog(this,
                    "No se pudo actualizar.");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                "Error al actualizar.");
        }
    }
    
    //Validaciones para regi y actualizar
    private boolean validarCampos() {
        if (Validaciones.estaVacio(txtDocumento.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el número de documento");
            txtDocumento.requestFocus();
            return false;
        }

        if (cboTipoDocumento.getSelectedItem().toString().equals("DNI")
            && !Validaciones.dniValido(txtDocumento.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El DNI debe tener 8 dígitos");
            txtDocumento.requestFocus();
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

        if (Validaciones.estaVacio(txtRuc.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el RUC");
            txtRuc.requestFocus();
            return false;
        }

        if (!Validaciones.rucValido(txtRuc.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El RUC debe tener 11 dígitos");
            txtRuc.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtRazonSocial.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la razón social");
            txtRazonSocial.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtContacto.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el contacto");
            txtContacto.requestFocus();
            return false;
        }
        return true;
    }
    
    
    private void eliminar() {
        if (txtId.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Busque primero un proveedor.");

            return;
        }

        int op = JOptionPane.showConfirmDialog(
            this,
            "¿Eliminar proveedor?",
            "Confirmación",
            JOptionPane.YES_NO_OPTION);

        if (op == JOptionPane.YES_OPTION) {
            if (controlador.eliminarProveedor(
                Integer.parseInt(txtId.getText()))) {

                JOptionPane.showMessageDialog(this,
                    "Proveedor eliminado.");

                listar();
                limpiar();

            }
        }
    }
    
    private void buscar() {
        String documento = txtDocumento.getText().trim();

        if (documento.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Ingrese un documento.");

            return;
        }

        Proveedor pro = controlador.buscarPorDocumento(documento);

        if (pro != null) {

            txtId.setText(String.valueOf(pro.getIdPersona()));
            cboTipoDocumento.setSelectedItem(pro.getTipoDocumento());
            txtDocumento.setText(pro.getNroDocumento());
            txtNombre.setText(pro.getNombre());
            txtApPaterno.setText(pro.getApPaterno());
            txtApMaterno.setText(pro.getApMaterno());

            if (pro.getFechaNacimiento() != null) {

                txtFechaNacimiento.setText(
                    formato.format(pro.getFechaNacimiento()));

            }

            cboSexo.setSelectedItem(pro.getSexo());
            txtTelefono.setText(pro.getTelefono());
            txtCorreo.setText(pro.getCorreo());
            txtDireccion.setText(pro.getDireccion());
            txtRuc.setText(pro.getRuc());
            txtRazonSocial.setText(pro.getRazonSocial());
            txtContacto.setText(pro.getContacto());
        } else {

            JOptionPane.showMessageDialog(this,
                "Proveedor no encontrado.");
        }
    }
    
    private void listar() {
        modeloTabla.setRowCount(0);

        List<Proveedor> lista = controlador.listarProveedores();

        for (Proveedor pro : lista) {

            modeloTabla.addRow(new Object[]{

                pro.getIdPersona(),
                pro.getNroDocumento(),
                pro.getNombre(),
                pro.getRuc(),
                pro.getRazonSocial(),
                pro.getContacto(),
                pro.getTelefono()
            });
        }
    }
    
    private void limpiar() {
        txtId.setText("");
        txtDocumento.setText("");
        txtNombre.setText("");
        txtApPaterno.setText("");
        txtApMaterno.setText("");
        txtFechaNacimiento.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtRuc.setText("");
        txtRazonSocial.setText("");
        txtContacto.setText("");

        cboTipoDocumento.setSelectedIndex(0);
        cboSexo.setSelectedIndex(0);

        txtDocumento.requestFocus();
    }
}

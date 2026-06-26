/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;
import controlador.ControladorEmpleado;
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
import modelo.Empleado;

/**
 *
 * @author UCF20429
 */
public class FrmEmpleado extends JInternalFrame{
    private ControladorEmpleado controlador = new ControladorEmpleado();
    private SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

    private JLabel lblTitulo, lblId, lblTipoDoc, lblDocumento, lblNombre;
    private JLabel lblApPaterno, lblApMaterno, lblFechaNacimiento, lblSexo;
    private JLabel lblTelefono, lblCorreo, lblDireccion, lblCodigo, lblFechaIngreso;
    private JLabel lblCargo, lblSueldo;

    private JTextField txtId, txtDocumento, txtNombre, txtApPaterno, txtApMaterno;
    private JTextField txtFechaNacimiento, txtTelefono, txtCorreo, txtDireccion;
    private JTextField txtCodigoEmpleado, txtFechaIngreso, txtCargo, txtSueldo;

    private JComboBox<String> cboTipoDoc, cboSexo;

    private JButton btnRegistrar, btnActualizar, btnEliminar, btnBuscar;
    private JButton btnListar, btnLimpiar;

    private JTable tablaEmpleado;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;

    public FrmEmpleado() {
        iniciarComponentes();
        listar();
    }

    private void iniciarComponentes() {

        setTitle("Gestión de Empleados");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE EMPLEADOS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(380, 15, 350, 30);

        lblId = new JLabel("ID:");
        lblId.setBounds(30, 70, 120, 25);
        txtId = new JTextField();
        txtId.setBounds(160, 70, 120, 25);
        txtId.setEditable(false);

        lblTipoDoc = new JLabel("Tipo Doc:");
        lblTipoDoc.setBounds(310, 70, 120, 25);
        cboTipoDoc = new JComboBox<>();
        cboTipoDoc.addItem("DNI");
        cboTipoDoc.addItem("Carnet");
        cboTipoDoc.addItem("Pasaporte");
        cboTipoDoc.setBounds(430, 70, 140, 25);

        lblDocumento = new JLabel("Nro Documento:");
        lblDocumento.setBounds(600, 70, 130, 25);
        txtDocumento = new JTextField();
        txtDocumento.setBounds(730, 70, 180, 25);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 110, 120, 25);
        txtNombre = new JTextField();
        txtNombre.setBounds(160, 110, 180, 25);

        lblApPaterno = new JLabel("Ap. Paterno:");
        lblApPaterno.setBounds(370, 110, 120, 25);
        txtApPaterno = new JTextField();
        txtApPaterno.setBounds(490, 110, 180, 25);

        lblApMaterno = new JLabel("Ap. Materno:");
        lblApMaterno.setBounds(700, 110, 120, 25);
        txtApMaterno = new JTextField();
        txtApMaterno.setBounds(820, 110, 180, 25);

        lblFechaNacimiento = new JLabel("Fecha Nac:");
        lblFechaNacimiento.setBounds(30, 150, 120, 25);
        txtFechaNacimiento = new JTextField();
        txtFechaNacimiento.setBounds(160, 150, 180, 25);
        txtFechaNacimiento.setToolTipText("Formato: dd/MM/yyyy");

        lblSexo = new JLabel("Sexo:");
        lblSexo.setBounds(370, 150, 120, 25);
        cboSexo = new JComboBox<>();
        cboSexo.addItem("Masculino");
        cboSexo.addItem("Femenino");
        cboSexo.setBounds(490, 150, 180, 25);

        lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(700, 150, 120, 25);
        txtTelefono = new JTextField();
        txtTelefono.setBounds(820, 150, 180, 25);

        lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(30, 190, 120, 25);
        txtCorreo = new JTextField();
        txtCorreo.setBounds(160, 190, 250, 25);

        lblDireccion = new JLabel("Dirección:");
        lblDireccion.setBounds(440, 190, 120, 25);
        txtDireccion = new JTextField();
        txtDireccion.setBounds(560, 190, 440, 25);

        lblCodigo = new JLabel("Código Emp:");
        lblCodigo.setBounds(30, 230, 120, 25);
        txtCodigoEmpleado = new JTextField();
        txtCodigoEmpleado.setBounds(160, 230, 180, 25);

        lblFechaIngreso = new JLabel("Fecha Ingreso:");
        lblFechaIngreso.setBounds(370, 230, 120, 25);
        txtFechaIngreso = new JTextField();
        txtFechaIngreso.setBounds(490, 230, 180, 25);
        txtFechaIngreso.setToolTipText("Formato: dd/MM/yyyy");

        lblCargo = new JLabel("Cargo:");
        lblCargo.setBounds(700, 230, 120, 25);
        txtCargo = new JTextField();
        txtCargo.setBounds(820, 230, 180, 25);

        lblSueldo = new JLabel("Sueldo:");
        lblSueldo.setBounds(30, 270, 120, 25);
        txtSueldo = new JTextField();
        txtSueldo.setBounds(160, 270, 180, 25);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(370, 270, 110, 30);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(490, 270, 110, 30);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(610, 270, 110, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(730, 270, 110, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(850, 270, 80, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(940, 270, 90, 30);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Tipo Doc");
        modeloTabla.addColumn("Documento");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Ap. Paterno");
        modeloTabla.addColumn("Ap. Materno");
        modeloTabla.addColumn("Teléfono");
        modeloTabla.addColumn("Cargo");
        modeloTabla.addColumn("Sueldo");

        tablaEmpleado = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaEmpleado);
        scrollTabla.setBounds(30, 330, 990, 260);

        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblId);
        panel.add(txtId);
        panel.add(lblTipoDoc);
        panel.add(cboTipoDoc);
        panel.add(lblDocumento);
        panel.add(txtDocumento);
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
        panel.add(lblCodigo);
        panel.add(txtCodigoEmpleado);
        panel.add(lblFechaIngreso);
        panel.add(txtFechaIngreso);
        panel.add(lblCargo);
        panel.add(txtCargo);
        panel.add(lblSueldo);
        panel.add(txtSueldo);

        panel.add(btnRegistrar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnLimpiar);
        panel.add(scrollTabla);

        add(panel);
    }

    private void registrar() {
        try {
            if (!validarCampos()) {
                return;
            }
            Empleado emp = leerDatos();

            if (controlador.registrarEmpleado(emp)) {
                JOptionPane.showMessageDialog(this, "Empleado registrado correctamente");
                listar();
                limpiar(); 
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar el empleado");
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
            
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Busque primero un empleado");
                return;
            }

            Empleado emp = leerDatos();
            emp.setIdPersona(Integer.parseInt(txtId.getText()));

            if (controlador.actualizarEmpleado(emp)) {
                JOptionPane.showMessageDialog(this, "Empleado actualizado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: revise los datos ingresados");
        }
    }

    //Validaciones vara registrar y  actualizar
    private boolean validarCampos() {

        if (Validaciones.estaVacio(txtDocumento.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el número de documento");
            txtDocumento.requestFocus();
            return false;
        }

        if (cboTipoDoc.getSelectedItem().toString().equals("DNI")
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

        if (!Validaciones.estaVacio(txtTelefono.getText())
                && !Validaciones.telefonoValido(txtTelefono.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El teléfono debe tener 9 dígitos");
            txtTelefono.requestFocus();
            return false;
        }

        if (!Validaciones.estaVacio(txtCorreo.getText())
                && !Validaciones.correoValido(txtCorreo.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Ingrese un correo válido");
            txtCorreo.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtCodigoEmpleado.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el código del empleado");
            txtCodigoEmpleado.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtFechaIngreso.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la fecha de ingreso");
            txtFechaIngreso.requestFocus();
            return false;
        }

        if (!Validaciones.fechaValida(txtFechaIngreso.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La fecha debe tener formato dd/MM/yyyy");
            txtFechaIngreso.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtCargo.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el cargo");
            txtCargo.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtSueldo.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el sueldo");
            txtSueldo.requestFocus();
            return false;
        }

        if (!Validaciones.decimalValido(txtSueldo.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El sueldo debe ser numérico");
            txtSueldo.requestFocus();
            return false;
        }

        if (Double.parseDouble(txtSueldo.getText().trim()) <= 0) {
            JOptionPane.showMessageDialog(this, "El sueldo debe ser mayor que cero");
            txtSueldo.requestFocus();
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
        return true;
    }

    private void eliminar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero un empleado");
            return;
        }

        int op = JOptionPane.showConfirmDialog(this, "¿Desea eliminar este empleado?");

        if (op == JOptionPane.YES_OPTION) {
            int idPersona = Integer.parseInt(txtId.getText());

            if (controlador.eliminarEmpleado(idPersona)) {
                JOptionPane.showMessageDialog(this, "Empleado eliminado");
                listar();
                limpiar();
            }
        }
    }

    private void buscar() {
        String documento = txtDocumento.getText().trim();

        if (documento.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el número de documento");
            return;
        }

        Empleado emp = controlador.buscarPorDocumento(documento);

        if (emp != null) {
            txtId.setText(String.valueOf(emp.getIdPersona()));
            cboTipoDoc.setSelectedItem(emp.getTipoDocumento());
            txtDocumento.setText(emp.getNroDocumento());
            txtNombre.setText(emp.getNombre());
            txtApPaterno.setText(emp.getApPaterno());
            txtApMaterno.setText(emp.getApMaterno());

            if (emp.getFechaNacimiento() != null) {
                txtFechaNacimiento.setText(formato.format(emp.getFechaNacimiento()));
            }

            cboSexo.setSelectedItem(emp.getSexo());
            txtTelefono.setText(emp.getTelefono());
            txtCorreo.setText(emp.getCorreo());
            txtDireccion.setText(emp.getDireccion());
            txtCodigoEmpleado.setText(emp.getCodigoEmpleado());

            if (emp.getFechaIngreso() != null) {
                txtFechaIngreso.setText(formato.format(emp.getFechaIngreso()));
            }

            txtCargo.setText(emp.getCargo());
            txtSueldo.setText(String.valueOf(emp.getSueldo()));

        } else {
            JOptionPane.showMessageDialog(this, "Empleado no encontrado");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);

        List<Empleado> lista = controlador.listarEmpleados();

        for (Empleado emp : lista) {
            modeloTabla.addRow(new Object[]{
                emp.getIdPersona(),
                emp.getTipoDocumento(),
                emp.getNroDocumento(),
                emp.getNombre(),
                emp.getApPaterno(),
                emp.getApMaterno(),
                emp.getTelefono(),
                emp.getCargo(),
                emp.getSueldo()
            });
        }
    }

    private Empleado leerDatos() throws Exception {
        
        Empleado emp = new Empleado();

        emp.setTipoDocumento(cboTipoDoc.getSelectedItem().toString());
        emp.setNroDocumento(txtDocumento.getText().trim());
        emp.setNombre(txtNombre.getText().trim());
        emp.setApPaterno(txtApPaterno.getText().trim());
        emp.setApMaterno(txtApMaterno.getText().trim());

        if (!txtFechaNacimiento.getText().trim().isEmpty()) {
            emp.setFechaNacimiento(formato.parse(txtFechaNacimiento.getText().trim()));
        }

        emp.setSexo(cboSexo.getSelectedItem().toString());
        emp.setTelefono(txtTelefono.getText().trim());
        emp.setCorreo(txtCorreo.getText().trim());
        emp.setDireccion(txtDireccion.getText().trim());
        emp.setEstado(true);

        emp.setCodigoEmpleado(txtCodigoEmpleado.getText().trim());
        emp.setFechaIngreso(formato.parse(txtFechaIngreso.getText().trim()));
        emp.setCargo(txtCargo.getText().trim());
        emp.setSueldo(Double.parseDouble(txtSueldo.getText().trim()));
        emp.setJefe(null);

        return emp;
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
        txtCodigoEmpleado.setText("");
        txtFechaIngreso.setText("");
        txtCargo.setText("");
        txtSueldo.setText("");
        cboTipoDoc.setSelectedIndex(0);
        cboSexo.setSelectedIndex(0);
        txtDocumento.requestFocus();
    }
}

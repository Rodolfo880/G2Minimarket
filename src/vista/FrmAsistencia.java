/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorAsistencia;
import controlador.ControladorEmpleado;
import modelo.Asistencia;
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UCF20429
 */
public class FrmAsistencia extends JInternalFrame {
    private ControladorAsistencia controlador = new ControladorAsistencia();
    private ControladorEmpleado controladorEmpleado = new ControladorEmpleado();
    private List<Empleado> listaEmpleados;

    private JLabel lblTitulo, lblIdAsistencia, lblEmpleado, lblFecha;
    private JLabel lblHoraEntrada, lblHoraSalida, lblEstado, lblObservacion;

    private JTextField txtIdAsistencia, txtFecha, txtHoraEntrada, txtHoraSalida;
    private JTextArea txtObservacion;

    private JComboBox<String> cboEmpleado, cboEstado;

    private JButton btnRegistrar, btnActualizar, btnEliminar, btnBuscar;
    private JButton btnListar, btnLimpiar;

    private JTable tablaAsistencia;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla, scrollObservacion;

    public FrmAsistencia() {
        iniciarComponentes();
         cargarEmpleados();
         listar();
    }

    private void iniciarComponentes() {

        setTitle("Gestión de Asistencias");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE ASISTENCIAS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(320, 15, 330, 30);

        lblIdAsistencia = new JLabel("ID Asistencia:");
        lblIdAsistencia.setBounds(40, 80, 130, 25);
        txtIdAsistencia = new JTextField();
        txtIdAsistencia.setBounds(170, 80, 170, 25);

        lblEmpleado = new JLabel("Empleado:");
        lblEmpleado.setBounds(380, 80, 120, 25);
        cboEmpleado = new JComboBox<>();
        cboEmpleado.addItem("Seleccione");
        cboEmpleado.setBounds(500, 80, 260, 25);

        lblFecha = new JLabel("Fecha:");
        lblFecha.setBounds(40, 125, 130, 25);
        txtFecha = new JTextField();
        txtFecha.setBounds(170, 125, 170, 25);
        txtFecha.setToolTipText("Formato: dd/MM/yyyy");

        lblHoraEntrada = new JLabel("Hora Entrada:");
        lblHoraEntrada.setBounds(380, 125, 120, 25);
        txtHoraEntrada = new JTextField();
        txtHoraEntrada.setBounds(500, 125, 170, 25);
        txtHoraEntrada.setToolTipText("Formato: HH:mm:ss");

        lblHoraSalida = new JLabel("Hora Salida:");
        lblHoraSalida.setBounds(40, 170, 130, 25);
        txtHoraSalida = new JTextField();
        txtHoraSalida.setBounds(170, 170, 170, 25);
        txtHoraSalida.setToolTipText("Formato: HH:mm:ss");

        lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(380, 170, 120, 25);
        cboEstado = new JComboBox<>();
        cboEstado.addItem("Presente");
        cboEstado.addItem("Tarde");
        cboEstado.addItem("Falta");
        cboEstado.addItem("Justificado");
        cboEstado.setBounds(500, 170, 170, 25);

        lblObservacion = new JLabel("Observación:");
        lblObservacion.setBounds(40, 215, 130, 25);

        txtObservacion = new JTextArea();
        txtObservacion.setLineWrap(true);
        txtObservacion.setWrapStyleWord(true);

        scrollObservacion = new JScrollPane(txtObservacion);
        scrollObservacion.setBounds(170, 215, 500, 60);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(80, 310, 110, 30);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(200, 310, 110, 30);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(320, 310, 110, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(440, 310, 110, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(560, 310, 90, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(660, 310, 100, 30);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID Asistencia");
        modeloTabla.addColumn("Empleado");
        modeloTabla.addColumn("Fecha");
        modeloTabla.addColumn("Hora Entrada");
        modeloTabla.addColumn("Hora Salida");
        modeloTabla.addColumn("Estado");
        modeloTabla.addColumn("Observación");

        tablaAsistencia = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaAsistencia);
        scrollTabla.setBounds(40, 370, 850, 160);

        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblIdAsistencia);
        panel.add(txtIdAsistencia);
        panel.add(lblEmpleado);
        panel.add(cboEmpleado);
        panel.add(lblFecha);
        panel.add(txtFecha);
        panel.add(lblHoraEntrada);
        panel.add(txtHoraEntrada);
        panel.add(lblHoraSalida);
        panel.add(txtHoraSalida);
        panel.add(lblEstado);
        panel.add(cboEstado);
        panel.add(lblObservacion);
        panel.add(scrollObservacion);

        panel.add(btnRegistrar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnLimpiar);

        panel.add(scrollTabla);

        add(panel);
    }

    //Metodos
    private void cargarEmpleados() {
        cboEmpleado.removeAllItems();
        listaEmpleados = controladorEmpleado.listarEmpleados();

        for (Empleado emp : listaEmpleados) {
            cboEmpleado.addItem(emp.getNombre() + " " + emp.getApPaterno());
            }
        }

    private Empleado obtenerEmpleadoSeleccionado() {
        int i = cboEmpleado.getSelectedIndex();
    
        if (i >= 0 && listaEmpleados != null && i < listaEmpleados.size()) {
            return listaEmpleados.get(i);
        }
        return null;
    }

    private Asistencia leerDatos() throws Exception {
        Asistencia asistencia = new Asistencia();
    
        asistencia.setEmpleado(obtenerEmpleadoSeleccionado());
        asistencia.setFecha(new java.text.SimpleDateFormat("dd/MM/yyyy").parse(txtFecha.getText().trim()));
        asistencia.setHoraEntrada(txtHoraEntrada.getText().trim());
        asistencia.setHoraSalida(txtHoraSalida.getText().trim());
        asistencia.setEstado(cboEstado.getSelectedItem().toString());
        asistencia.setObservacion(txtObservacion.getText().trim());

        return asistencia;
    }

    private void registrar() {
        try {
            if (!validarCampos()) {
                return;
            }
            Asistencia asistencia = leerDatos();

            if (asistencia.getEmpleado() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            return;
        }

        if (controlador.registrarAsistencia(asistencia)) {
            JOptionPane.showMessageDialog(this, "Asistencia registrada correctamente");
            listar();
            limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar asistencia");
            }

            } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Revise fecha u horas. Formato fecha: dd/MM/yyyy, hora: HH:mm:ss");
        }
    }

    private void actualizar() {
        try {
            if (!validarCampos()) {
            return;
        }
        if (txtIdAsistencia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero una asistencia");
            return;
        }

        Asistencia asistencia = leerDatos();
        asistencia.setIdAsistencia(Integer.parseInt(txtIdAsistencia.getText().trim()));

        if (controlador.actualizarAsistencia(asistencia)) {
            JOptionPane.showMessageDialog(this, "Asistencia actualizada correctamente");
            listar();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar asistencia");
        }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Revise fecha u horas. Formato fecha: dd/MM/yyyy, hora: HH:mm:ss");
        }
    }

    //Validacipnes 
    private boolean validarCampos() {

        if (cboEmpleado.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            cboEmpleado.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtFecha.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la fecha");
            txtFecha.requestFocus();
            return false;
        }

        if (!Validaciones.fechaValida(txtFecha.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La fecha debe tener formato dd/MM/yyyy");
            txtFecha.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtHoraEntrada.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la hora de entrada");
            txtHoraEntrada.requestFocus();
            return false;
        }

        if (!Validaciones.horaValida(txtHoraEntrada.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La hora de entrada debe tener formato HH:mm:ss");
            txtHoraEntrada.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtHoraSalida.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la hora de salida");
            txtHoraSalida.requestFocus();
            return false;
        }

        if (!Validaciones.horaValida(txtHoraSalida.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La hora de salida debe tener formato HH:mm:ss");
            txtHoraSalida.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtObservacion.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese una observación");
            txtObservacion.requestFocus();
            return false;
        }

        return true;
    }

    private void eliminar() {
        if (txtIdAsistencia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero una asistencia");
            return;
        }

        int op = JOptionPane.showConfirmDialog(
                this,
                "¿Desea eliminar esta asistencia?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (op == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtIdAsistencia.getText().trim());

            if (controlador.eliminarAsistencia(id)) {
                JOptionPane.showMessageDialog(this, "Asistencia eliminada correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar asistencia");
            }
        }
    }

    private void buscar() {
        try {
            int id = Integer.parseInt(txtIdAsistencia.getText().trim());
    
            Asistencia asistencia = controlador.buscarAsistencia(id);
    
            if (asistencia != null) {
                txtFecha.setText(new java.text.SimpleDateFormat("dd/MM/yyyy").format(asistencia.getFecha()));
                txtHoraEntrada.setText(asistencia.getHoraEntrada());
                txtHoraSalida.setText(asistencia.getHoraSalida());
            cboEstado.setSelectedItem(asistencia.getEstado());
            txtObservacion.setText(asistencia.getObservacion());

            if (asistencia.getEmpleado() != null) {
                cboEmpleado.setSelectedItem(
                        asistencia.getEmpleado().getNombre() + " " + asistencia.getEmpleado().getApPaterno()
                    );
                }
            } else {
                JOptionPane.showMessageDialog(this, "Asistencia no encontrada");
            }
    
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);

        List<Asistencia> lista = controlador.listarAsistencias();

        for (Asistencia a : lista) {
            modeloTabla.addRow(new Object[]{
                a.getIdAsistencia(),
                a.getEmpleado().getNombre() + " " + a.getEmpleado().getApPaterno(),
                a.getFecha(),
                a.getHoraEntrada(),
                a.getHoraSalida(),
                a.getEstado(),
                a.getObservacion()
            });
        }
    }

    private void limpiar() {
        txtIdAsistencia.setText("");
        txtFecha.setText("");
        txtHoraEntrada.setText("");
        txtHoraSalida.setText("");
        txtObservacion.setText("");

        if (cboEmpleado.getItemCount() > 0) {
            cboEmpleado.setSelectedIndex(0);
        }

        cboEstado.setSelectedIndex(0);
        txtIdAsistencia.requestFocus();
    }
}

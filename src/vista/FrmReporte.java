/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorReporte;
import controlador.ControladorEmpleado;
import controlador.ControladorInventario;
import modelo.Reporte;
import modelo.Empleado;
import modelo.Inventario;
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
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UCF20429
 */
public class FrmReporte extends JInternalFrame{
    private ControladorReporte controlador = new ControladorReporte();
    private ControladorEmpleado controladorEmpleado = new ControladorEmpleado();
    private ControladorInventario controladorInventario = new ControladorInventario();
    
    private List<Empleado> listaEmpleados;
    private List<Inventario> listaInventario;

    private JLabel lblTitulo, lblIdReporte, lblEmpleado, lblTipoReporte;
    private JLabel lblFechaInicio, lblFechaFin, lblTotalVentas, lblTotalProductos;

    private JTextField txtIdReporte, txtFechaInicio, txtFechaFin;
    private JTextField txtTotalVentas, txtTotalProductos;

    private JComboBox<String> cboEmpleado, cboTipoReporte;

    private JButton btnGenerar, btnBuscar, btnListar, btnLimpiar, btnExportar;

    private JTable tablaReporte;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;

    public FrmReporte() {
        iniciarComponentes();
        cargarEmpleados();
        listar();
    }

    private void iniciarComponentes() {

        setTitle("Gestión de Reportes");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE REPORTES");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(360, 15, 320, 30);

        lblIdReporte = new JLabel("ID Reporte:");
        lblIdReporte.setBounds(40, 80, 130, 25);
        txtIdReporte = new JTextField();
        txtIdReporte.setBounds(170, 80, 170, 25);

        lblEmpleado = new JLabel("Empleado:");
        lblEmpleado.setBounds(380, 80, 120, 25);
        cboEmpleado = new JComboBox<>();
        cboEmpleado.addItem("Seleccione");
        cboEmpleado.setBounds(500, 80, 250, 25);

        lblTipoReporte = new JLabel("Tipo Reporte:");
        lblTipoReporte.setBounds(40, 125, 130, 25);
        cboTipoReporte = new JComboBox<>();
        cboTipoReporte.addItem("Seleccione");
        cboTipoReporte.addItem("Ventas");
        cboTipoReporte.addItem("Inventario");
        cboTipoReporte.addItem("Compras");
        cboTipoReporte.addItem("Productos más vendidos");
        cboTipoReporte.setBounds(170, 125, 220, 25);

        lblFechaInicio = new JLabel("Fecha Inicio:");
        lblFechaInicio.setBounds(420, 125, 120, 25);
        txtFechaInicio = new JTextField();
        txtFechaInicio.setBounds(540, 125, 170, 25);
        txtFechaInicio.setToolTipText("Formato: dd/MM/yyyy");

        lblFechaFin = new JLabel("Fecha Fin:");
        lblFechaFin.setBounds(40, 170, 130, 25);
        txtFechaFin = new JTextField();
        txtFechaFin.setBounds(170, 170, 170, 25);
        txtFechaFin.setToolTipText("Formato: dd/MM/yyyy");

        lblTotalVentas = new JLabel("Total Ventas:");
        lblTotalVentas.setBounds(380, 170, 120, 25);
        txtTotalVentas = new JTextField();
        txtTotalVentas.setBounds(500, 170, 170, 25);
        txtTotalVentas.setEditable(false);

        lblTotalProductos = new JLabel("Total Productos:");
        lblTotalProductos.setBounds(700, 170, 130, 25);
        txtTotalProductos = new JTextField();
        txtTotalProductos.setBounds(830, 170, 120, 25);
        txtTotalProductos.setEditable(false);

        btnGenerar = new JButton("Generar");
        btnGenerar.setBounds(120, 230, 110, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(240, 230, 110, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(360, 230, 90, 30);

        btnExportar = new JButton("Exportar");
        btnExportar.setBounds(460, 230, 110, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(580, 230, 100, 30);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID Reporte");
        modeloTabla.addColumn("Empleado");
        modeloTabla.addColumn("Tipo Reporte");
        modeloTabla.addColumn("Fecha Inicio");
        modeloTabla.addColumn("Fecha Fin");
        modeloTabla.addColumn("Descripción");
        modeloTabla.addColumn("Total");

        tablaReporte = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaReporte);
        scrollTabla.setBounds(40, 300, 900, 220);

        btnGenerar.addActionListener(e -> generar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnExportar.addActionListener(e -> exportar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblIdReporte);
        panel.add(txtIdReporte);
        panel.add(lblEmpleado);
        panel.add(cboEmpleado);
        panel.add(lblTipoReporte);
        panel.add(cboTipoReporte);
        panel.add(lblFechaInicio);
        panel.add(txtFechaInicio);
        panel.add(lblFechaFin);
        panel.add(txtFechaFin);
        panel.add(lblTotalVentas);
        panel.add(txtTotalVentas);
        panel.add(lblTotalProductos);
        panel.add(txtTotalProductos);

        panel.add(btnGenerar);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnExportar);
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

    private Reporte leerDatos() throws Exception {
        Reporte reporte = new Reporte();

        reporte.setEmpleado(obtenerEmpleadoSeleccionado());
        reporte.setFechaInicio(new java.text.SimpleDateFormat("dd/MM/yyyy").parse(txtFechaInicio.getText().trim()));
        reporte.setFechaFin(new java.text.SimpleDateFormat("dd/MM/yyyy").parse(txtFechaFin.getText().trim()));
        reporte.setTipoReporte(cboTipoReporte.getSelectedItem().toString());
        reporte.setDescripcion("Reporte generado desde el sistema");

        double total = 0;

        if (!txtTotalVentas.getText().trim().isEmpty()) {
            total = Double.parseDouble(txtTotalVentas.getText().trim());
        }

        reporte.setTotal(total);
        reporte.setInventario(null);
        return reporte;
    }

    private void generar() {
        try {
            if (!validarCampos()) {
                return;
            }
        
            Reporte reporte = leerDatos();

            if (reporte.getEmpleado() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un empleado");
                return;
            }

            if (cboTipoReporte.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Seleccione el tipo de reporte");
                return;
            }

            if (controlador.registrarReporte(reporte)) {
                JOptionPane.showMessageDialog(this, "Reporte generado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo generar el reporte");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Revise las fechas. Formato: dd/MM/yyyy");
        }
    }

    private void buscar() {
        try {
            int id = Integer.parseInt(txtIdReporte.getText().trim());

            Reporte reporte = controlador.buscarReporte(id);
    
            if (reporte != null) {
                txtFechaInicio.setText(new java.text.SimpleDateFormat("dd/MM/yyyy").format(reporte.getFechaInicio()));
                txtFechaFin.setText(new java.text.SimpleDateFormat("dd/MM/yyyy").format(reporte.getFechaFin()));
                cboTipoReporte.setSelectedItem(reporte.getTipoReporte());
                txtTotalVentas.setText(String.valueOf(reporte.getTotal()));

                if (reporte.getEmpleado() != null) {
                    cboEmpleado.setSelectedItem(
                    reporte.getEmpleado().getNombre() + " " + reporte.getEmpleado().getApPaterno());
                }
            } else {
                JOptionPane.showMessageDialog(this, "Reporte no encontrado");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);

        List<Reporte> lista = controlador.listarReportes();

        for (Reporte r : lista) {
            modeloTabla.addRow(new Object[]{
            r.getIdReporte(),
            r.getEmpleado().getNombre() + " " + r.getEmpleado().getApPaterno(),
            r.getTipoReporte(),
            r.getFechaInicio(),
            r.getFechaFin(),
            r.getDescripcion(),
            r.getTotal()
            });
        }
    }

    private void exportar() {
        JOptionPane.showMessageDialog(this, "Exportación pendiente para la siguiente mejora");
    }


    //validaciones
    private boolean validarCampos() {

        if (cboEmpleado.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            cboEmpleado.requestFocus();
            return false;
        }

        if (cboTipoReporte.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Seleccione el tipo de reporte");
            cboTipoReporte.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtFechaInicio.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la fecha de inicio");
            txtFechaInicio.requestFocus();
            return false;
        }
    
        if (!Validaciones.fechaValida(txtFechaInicio.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La fecha de inicio debe tener formato dd/MM/yyyy");
            txtFechaInicio.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtFechaFin.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la fecha fin");
            txtFechaFin.requestFocus();
            return false;
        }

        if (!Validaciones.fechaValida(txtFechaFin.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La fecha fin debe tener formato dd/MM/yyyy");
            txtFechaFin.requestFocus();
            return false;
        }

        if (!Validaciones.estaVacio(txtTotalVentas.getText())
            && !Validaciones.decimalValido(txtTotalVentas.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El total de ventas debe ser numérico");
            txtTotalVentas.requestFocus();
            return false;
        }

        if (!Validaciones.estaVacio(txtTotalProductos.getText())
            && !Validaciones.enteroValido(txtTotalProductos.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El total de productos debe ser numérico");
            txtTotalProductos.requestFocus();
            return false;
        }
        return true;
    }
    
    private void limpiar() {
        txtIdReporte.setText("");
        txtFechaInicio.setText("");
        txtFechaFin.setText("");
        txtTotalVentas.setText("");
        txtTotalProductos.setText("");

        if (cboEmpleado.getItemCount() > 0) {
            cboEmpleado.setSelectedIndex(0);
        }
    
        cboTipoReporte.setSelectedIndex(0);
        modeloTabla.setRowCount(0);
        txtIdReporte.requestFocus();
    }
}

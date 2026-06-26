/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorVenta;
import controlador.ControladorCliente;
import controlador.ControladorEmpleado;
import controlador.ControladorProducto;
import modelo.*;

import java.util.Date;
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
public class FrmVenta extends JInternalFrame{
    private ControladorVenta controlador = new ControladorVenta();
    private ControladorCliente controladorCliente = new ControladorCliente();
    private ControladorEmpleado controladorEmpleado = new ControladorEmpleado();
    private ControladorProducto controladorProducto = new ControladorProducto();

    private List<Cliente> listaClientes;
    private List<Empleado> listaEmpleados;
    private List<Producto> listaProductos;

    private Venta ventaActual = new Venta();

    private JLabel lblTitulo, lblIdVenta, lblCliente, lblEmpleado, lblFecha, lblHora;
    private JLabel lblProducto, lblCantidad, lblPrecioUnitario, lblSubtotal;
    private JLabel lblSubTotalGeneral, lblIgv, lblTotal;

    private JTextField txtIdVenta, txtFecha, txtHora, txtCantidad;
    private JTextField txtPrecioUnitario, txtSubtotal;
    private JTextField txtSubTotalGeneral, txtIgv, txtTotal;

    private JComboBox<String> cboCliente, cboEmpleado, cboProducto;

    private JButton btnAgregarDetalle, btnQuitarDetalle, btnRegistrarVenta;
    private JButton btnBuscar, btnListar, btnLimpiar;

    private JTable tablaDetalleVenta;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;
    
    private JTable tablaVentas;
    private DefaultTableModel modeloVentas;
    private JScrollPane scrollVentas;

    public FrmVenta() {
        iniciarComponentes();
        cargarClientes();
        cargarEmpleados();
        cargarProductos();
        listar();
    }

    private void iniciarComponentes() {

        setTitle("Gestión de Ventas");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE VENTAS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(410, 15, 280, 30);

        lblIdVenta = new JLabel("ID Venta:");
        lblIdVenta.setBounds(30, 70, 120, 25);
        txtIdVenta = new JTextField();
        txtIdVenta.setBounds(160, 70, 170, 25);

        lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(370, 70, 120, 25);
        cboCliente = new JComboBox<>();
        cboCliente.addItem("Seleccione");
        cboCliente.setBounds(490, 70, 230, 25);

        lblEmpleado = new JLabel("Empleado:");
        lblEmpleado.setBounds(750, 70, 120, 25);
        cboEmpleado = new JComboBox<>();
        cboEmpleado.addItem("Seleccione");
        cboEmpleado.setBounds(850, 70, 150, 25);

        lblFecha = new JLabel("Fecha:");
        lblFecha.setBounds(30, 110, 120, 25);
        txtFecha = new JTextField();
        txtFecha.setBounds(160, 110, 170, 25);
        txtFecha.setToolTipText("Formato: dd/MM/yyyy");

        lblHora = new JLabel("Hora:");
        lblHora.setBounds(370, 110, 120, 25);
        txtHora = new JTextField();
        txtHora.setBounds(490, 110, 170, 25);
        txtHora.setToolTipText("Formato: HH:mm:ss");

        lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(30, 155, 120, 25);
        cboProducto = new JComboBox<>();
        cboProducto.addItem("Seleccione");
        cboProducto.setBounds(160, 155, 230, 25);

        lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(420, 155, 120, 25);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(520, 155, 120, 25);

        lblPrecioUnitario = new JLabel("Precio Unitario:");
        lblPrecioUnitario.setBounds(670, 155, 120, 25);
        txtPrecioUnitario = new JTextField();
        txtPrecioUnitario.setBounds(800, 155, 170, 25);

        lblSubtotal = new JLabel("Subtotal:");
        lblSubtotal.setBounds(30, 200, 120, 25);
        txtSubtotal = new JTextField();
        txtSubtotal.setBounds(160, 200, 170, 25);
        txtSubtotal.setEditable(false);

        btnAgregarDetalle = new JButton("Agregar Detalle");
        btnAgregarDetalle.setBounds(360, 200, 150, 30);

        btnQuitarDetalle = new JButton("Quitar Detalle");
        btnQuitarDetalle.setBounds(520, 200, 140, 30);

        btnRegistrarVenta = new JButton("Registrar Venta");
        btnRegistrarVenta.setBounds(670, 200, 150, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(830, 200, 90, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(930, 200, 80, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(830, 240, 180, 30);

        //Tabla de detalle venta
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Producto");
        modeloTabla.addColumn("Cantidad");
        modeloTabla.addColumn("Precio Unitario");
        modeloTabla.addColumn("Subtotal");

        tablaDetalleVenta = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaDetalleVenta);
        scrollTabla.setBounds(30, 300, 990, 200);
        
        //Tabla de ventas registradas
        modeloVentas = new DefaultTableModel();
        modeloVentas.addColumn("ID");
        modeloVentas.addColumn("Fecha");
        modeloVentas.addColumn("Cliente");
        modeloVentas.addColumn("Empleado");
        modeloVentas.addColumn("Total");

        tablaVentas = new JTable(modeloVentas);
        scrollVentas = new JScrollPane(tablaVentas);
        scrollVentas.setBounds(30, 520, 620, 90);
        panel.add(scrollVentas);
        

        lblSubTotalGeneral = new JLabel("SUBTOTAL:");
        lblSubTotalGeneral.setFont(new Font("Arial", Font.BOLD, 15));
        lblSubTotalGeneral.setBounds(670, 520, 120, 25);

        txtSubTotalGeneral = new JTextField();
        txtSubTotalGeneral.setFont(new Font("Arial", Font.BOLD, 15));
        txtSubTotalGeneral.setBounds(800, 520, 170, 25);
        txtSubTotalGeneral.setEditable(false);

        lblIgv = new JLabel("IGV:");
        lblIgv.setFont(new Font("Arial", Font.BOLD, 15));
        lblIgv.setBounds(670, 550, 120, 25);

        txtIgv = new JTextField();
        txtIgv.setFont(new Font("Arial", Font.BOLD, 15));
        txtIgv.setBounds(800, 550, 170, 25);
        txtIgv.setEditable(false);

        lblTotal = new JLabel("TOTAL:");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 15));
        lblTotal.setBounds(670, 580, 120, 25);

        txtTotal = new JTextField();
        txtTotal.setFont(new Font("Arial", Font.BOLD, 15));
        txtTotal.setBounds(800, 580, 170, 25);
        txtTotal.setEditable(false);

        btnAgregarDetalle.addActionListener(e -> agregarDetalle());
        btnQuitarDetalle.addActionListener(e -> quitarDetalle());
        btnRegistrarVenta.addActionListener(e -> registrarVenta());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblIdVenta);
        panel.add(txtIdVenta);
        panel.add(lblCliente);
        panel.add(cboCliente);
        panel.add(lblEmpleado);
        panel.add(cboEmpleado);
        panel.add(lblFecha);
        panel.add(txtFecha);
        panel.add(lblHora);
        panel.add(txtHora);
        panel.add(lblProducto);
        panel.add(cboProducto);
        panel.add(lblCantidad);
        panel.add(txtCantidad);
        panel.add(lblPrecioUnitario);
        panel.add(txtPrecioUnitario);
        panel.add(lblSubtotal);
        panel.add(txtSubtotal);

        panel.add(btnAgregarDetalle);
        panel.add(btnQuitarDetalle);
        panel.add(btnRegistrarVenta);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnLimpiar);

        panel.add(scrollTabla);

        panel.add(lblSubTotalGeneral);
        panel.add(txtSubTotalGeneral);
        panel.add(lblIgv);
        panel.add(txtIgv);
        panel.add(lblTotal);
        panel.add(txtTotal);

        add(panel);
    }

    //Metodos
    private void cargarClientes() {
        cboCliente.removeAllItems();
        listaClientes = controladorCliente.listarClientes();

        for (Cliente c : listaClientes) {
            cboCliente.addItem(c.getNombre() + " " + c.getApPaterno());
        }
    }

    private void cargarEmpleados() {
        cboEmpleado.removeAllItems();
        listaEmpleados = controladorEmpleado.listarEmpleados();

        for (Empleado e : listaEmpleados) {
            cboEmpleado.addItem(e.getNombre() + " " + e.getApPaterno());
        }
    }

    private void cargarProductos() {
        cboProducto.removeAllItems();
        listaProductos = controladorProducto.listarProductos();

        for (Producto p : listaProductos) {
            cboProducto.addItem(p.getNombre());
        }
    }

    private Cliente obtenerClienteSeleccionado() {
        int i = cboCliente.getSelectedIndex();

        if (i >= 0 && listaClientes != null && i < listaClientes.size()) {
            return listaClientes.get(i);
        }

        return null;
    }

    private Empleado obtenerEmpleadoSeleccionado() {
        int i = cboEmpleado.getSelectedIndex();

        if (i >= 0 && listaEmpleados != null && i < listaEmpleados.size()) {
            return listaEmpleados.get(i);
        }

        return null;
    }

    private Producto obtenerProductoSeleccionado() {
        int i = cboProducto.getSelectedIndex();

        if (i >= 0 && listaProductos != null && i < listaProductos.size()) {
            return listaProductos.get(i);
        }

        return null;
    }

    private void agregarDetalle() {
        try {
            if (!validarDetalle()) {
                return;
            }
            
            Producto producto = obtenerProductoSeleccionado();

            if (producto == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un producto");
                return;
            }

            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            double precio = Double.parseDouble(txtPrecioUnitario.getText().trim());

            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor que cero");
                return;
            }

            if (cantidad > producto.getStock()) {
                JOptionPane.showMessageDialog(this, "Stock insuficiente");
                return;
            }

            double subtotal = cantidad * precio;

            DetalleVenta detalle = new DetalleVenta();
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setPrecioUnitario(precio);
            detalle.setSubtotal(subtotal);

            ventaActual.getDetallesVenta().add(detalle);

            modeloTabla.addRow(new Object[]{
                producto.getNombre(),
                cantidad,
                precio,
                subtotal
            });

            txtSubtotal.setText(String.valueOf(subtotal));

            calcularTotales();

            txtCantidad.setText("");
            txtPrecioUnitario.setText("");
            txtSubtotal.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese cantidad y precio válidos");
        }
    }

    private void quitarDetalle() {
        int fila = tablaDetalleVenta.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un detalle");
            return;
        }

        ventaActual.getDetallesVenta().remove(fila);
        modeloTabla.removeRow(fila);
        calcularTotales();
    }

    private void calcularTotales() {
        double subtotal = 0;

        for (DetalleVenta d : ventaActual.getDetallesVenta()) {
            subtotal += d.getSubtotal();
        }
    
        double igv = subtotal * 0.18;
        double total = subtotal + igv;

        txtSubTotalGeneral.setText(String.format("%.2f", subtotal));
        txtIgv.setText(String.format("%.2f", igv));
        txtTotal.setText(String.format("%.2f", total));
    }

    private void registrarVenta() {
        try {
            if (!validarVenta()) {
                return;
            }
            
            Cliente cliente = obtenerClienteSeleccionado();
            Empleado empleado = obtenerEmpleadoSeleccionado();

            if (cliente == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente");
                return;
            }

            if (empleado == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un empleado");
                return;
            }

            if (ventaActual.getDetallesVenta().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Agregue productos a la venta");
                return;
            }

            ventaActual.setCliente(cliente);
            ventaActual.setEmpleado(empleado);
            ventaActual.setFecha(new Date());
            ventaActual.setHora(java.time.LocalTime.now().withNano(0).toString());
            ventaActual.setSubtotal(Double.parseDouble(txtSubTotalGeneral.getText()));
            ventaActual.setIgv(Double.parseDouble(txtIgv.getText()));
            ventaActual.setTotal(Double.parseDouble(txtTotal.getText()));

            if (controlador.registrarVenta(ventaActual)) {
                JOptionPane.showMessageDialog(this, "Venta registrada correctamente");
                limpiar();
                cargarProductos();
                listar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar la venta");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al registrar venta");
        }
    }

    private void buscar() {
        try {
            int idVenta = Integer.parseInt(txtIdVenta.getText().trim());

            Venta venta = controlador.buscarVenta(idVenta);

            if (venta != null) {
                txtFecha.setText(String.valueOf(venta.getFecha()));
                txtHora.setText(venta.getHora());
                txtSubTotalGeneral.setText(String.valueOf(venta.getSubtotal()));
                txtIgv.setText(String.valueOf(venta.getIgv()));
                txtTotal.setText(String.valueOf(venta.getTotal()));

                if (venta.getCliente() != null) {
                    cboCliente.setSelectedItem(
                    venta.getCliente().getNombre() + " " + venta.getCliente().getApPaterno()
                    );
                }

                if (venta.getEmpleado() != null) {
                    cboEmpleado.setSelectedItem(
                    venta.getEmpleado().getNombre() + " " + venta.getEmpleado().getApPaterno()
                );
            }

            modeloTabla.setRowCount(0);

            for (DetalleVenta d : venta.getDetallesVenta()) {
                modeloTabla.addRow(new Object[]{
                    d.getProducto().getNombre(),
                    d.getCantidad(),
                    d.getPrecioUnitario(),
                    d.getSubtotal()
                });
            }

            } else {
                JOptionPane.showMessageDialog(this, "Venta no encontrada");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);

        List<Venta> lista = controlador.listarVentas();
    
        for (Venta v : lista) {
            modeloTabla.addRow(new Object[]{
            "Venta ID: " + v.getIdVenta(),
            "",
            "",
            v.getTotal()
            });
        }
    }

    private void limpiar() {
        txtIdVenta.setText("");
        txtFecha.setText("");
        txtHora.setText("");
        txtCantidad.setText("");
        txtPrecioUnitario.setText("");
        txtSubtotal.setText("");
        txtSubTotalGeneral.setText("");
        txtIgv.setText("");
        txtTotal.setText("");

        if (cboCliente.getItemCount() > 0) cboCliente.setSelectedIndex(0);
        if (cboEmpleado.getItemCount() > 0) cboEmpleado.setSelectedIndex(0);
        if (cboProducto.getItemCount() > 0) cboProducto.setSelectedIndex(0);

        ventaActual = new Venta();
    
        txtIdVenta.requestFocus();
    }

    //validaciones
    private boolean validarDetalle() {
        if (cboProducto.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto");
            cboProducto.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtCantidad.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la cantidad");
            txtCantidad.requestFocus();
            return false;
        }

        if (!Validaciones.enteroValido(txtCantidad.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser numérica");
            txtCantidad.requestFocus();
            return false;
        }

        if (Integer.parseInt(txtCantidad.getText().trim()) <= 0) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor que cero");
            txtCantidad.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtPrecioUnitario.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el precio unitario");
            txtPrecioUnitario.requestFocus();
            return false;
        }

        if (!Validaciones.decimalValido(txtPrecioUnitario.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El precio debe ser numérico");
            txtPrecioUnitario.requestFocus();
            return false;
        }

        if (Double.parseDouble(txtPrecioUnitario.getText().trim()) <= 0) {
            JOptionPane.showMessageDialog(this, "El precio debe ser mayor que cero");
            txtPrecioUnitario.requestFocus();
            return false;
        }

        Producto producto = obtenerProductoSeleccionado();

        if (producto != null &&
            Integer.parseInt(txtCantidad.getText().trim()) > producto.getStock()) {

            JOptionPane.showMessageDialog(this,
           "Stock insuficiente.\nStock disponible: " + producto.getStock());

            txtCantidad.requestFocus();
            return false;
        }
        return true;
    }

    private boolean validarVenta() {

        if (cboCliente.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente");
            cboCliente.requestFocus();
            return false;
        }

        if (cboEmpleado.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            cboEmpleado.requestFocus();
            return false;
        }

        if (ventaActual.getDetallesVenta().isEmpty()) {
            JOptionPane.showMessageDialog(this,
            "Debe agregar al menos un producto a la venta");
            return false;
        }
        return true;
    }
}

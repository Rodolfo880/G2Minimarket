/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorCompra;
import controlador.ControladorProveedor;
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
public class FrmCompra extends JInternalFrame{
    private ControladorCompra controlador = new ControladorCompra();
    private ControladorProveedor controladorProveedor = new ControladorProveedor();
    private ControladorEmpleado controladorEmpleado = new ControladorEmpleado();
    private ControladorProducto controladorProducto = new ControladorProducto();

    private List<Proveedor> listaProveedores;
    private List<Empleado> listaEmpleados;
    private List<Producto> listaProductos;

    private Compra compraActual = new Compra();

    private JLabel lblTitulo, lblIdCompra, lblProveedor, lblEmpleado, lblFecha;
    private JLabel lblProducto, lblCantidad, lblPrecioCompra, lblSubtotal, lblTotal;

    private JTextField txtIdCompra, txtFecha, txtCantidad, txtPrecioCompra;
    private JTextField txtSubtotal, txtTotal;

    private JComboBox<String> cboProveedor, cboEmpleado, cboProducto;

    private JButton btnAgregarDetalle, btnQuitarDetalle, btnRegistrarCompra;
    private JButton btnBuscar, btnListar, btnLimpiar;

    private JTable tablaDetalleCompra;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;
    
    private JTable tablaCompras;
    private DefaultTableModel modeloCompras;
    private JScrollPane scrollCompras;

    public FrmCompra() {
        iniciarComponentes();
        cargarProveedores();
        cargarEmpleados();
        cargarProductos();
        listar();
    }

    private void iniciarComponentes() {

        setTitle("Gestión de Compras");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE COMPRAS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(390, 15, 300, 30);

        lblIdCompra = new JLabel("ID Compra:");
        lblIdCompra.setBounds(30, 70, 120, 25);
        txtIdCompra = new JTextField();
        txtIdCompra.setBounds(160, 70, 170, 25);

        lblProveedor = new JLabel("Proveedor:");
        lblProveedor.setBounds(370, 70, 120, 25);
        cboProveedor = new JComboBox<>();
        cboProveedor.addItem("Seleccione");
        cboProveedor.setBounds(490, 70, 230, 25);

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

        lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(370, 110, 120, 25);
        cboProducto = new JComboBox<>();
        cboProducto.addItem("Seleccione");
        cboProducto.setBounds(490, 110, 230, 25);

        lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(30, 155, 120, 25);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(160, 155, 170, 25);

        lblPrecioCompra = new JLabel("Precio Compra:");
        lblPrecioCompra.setBounds(370, 155, 120, 25);
        txtPrecioCompra = new JTextField();
        txtPrecioCompra.setBounds(490, 155, 170, 25);

        lblSubtotal = new JLabel("Subtotal:");
        lblSubtotal.setBounds(700, 155, 120, 25);
        txtSubtotal = new JTextField();
        txtSubtotal.setBounds(800, 155, 170, 25);
        txtSubtotal.setEditable(false);

        btnAgregarDetalle = new JButton("Agregar Detalle");
        btnAgregarDetalle.setBounds(160, 210, 150, 30);

        btnQuitarDetalle = new JButton("Quitar Detalle");
        btnQuitarDetalle.setBounds(330, 210, 140, 30);

        btnRegistrarCompra = new JButton("Registrar Compra");
        btnRegistrarCompra.setBounds(490, 210, 160, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(670, 210, 100, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(790, 210, 90, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(900, 210, 100, 30);

         // Tabla de detalle
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Producto");
        modeloTabla.addColumn("Cantidad");
        modeloTabla.addColumn("Precio Compra");
        modeloTabla.addColumn("Subtotal");

        tablaDetalleCompra = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaDetalleCompra);
        scrollTabla.setBounds(30, 300, 990, 220);
        
        // Tabla de compras registradas
        modeloCompras = new DefaultTableModel();
        modeloCompras.addColumn("ID");
        modeloCompras.addColumn("Fecha");
        modeloCompras.addColumn("Proveedor");
        modeloCompras.addColumn("Empleado");
        modeloCompras.addColumn("Total");

        tablaCompras = new JTable(modeloCompras);
        scrollCompras = new JScrollPane(tablaCompras);
        scrollCompras.setBounds(30, 520, 620, 90);
        panel.add(scrollCompras);

        lblTotal = new JLabel("TOTAL:");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setBounds(700, 540, 100, 30);

        txtTotal = new JTextField();
        txtTotal.setFont(new Font("Arial", Font.BOLD, 16));
        txtTotal.setBounds(800, 540, 170, 30);
        txtTotal.setEditable(false);

        btnAgregarDetalle.addActionListener(e -> agregarDetalle());
        btnQuitarDetalle.addActionListener(e -> quitarDetalle());
        btnRegistrarCompra.addActionListener(e -> registrarCompra());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblIdCompra);
        panel.add(txtIdCompra);
        panel.add(lblProveedor);
        panel.add(cboProveedor);
        panel.add(lblEmpleado);
        panel.add(cboEmpleado);
        panel.add(lblFecha);
        panel.add(txtFecha);
        panel.add(lblProducto);
        panel.add(cboProducto);
        panel.add(lblCantidad);
        panel.add(txtCantidad);
        panel.add(lblPrecioCompra);
        panel.add(txtPrecioCompra);
        panel.add(lblSubtotal);
        panel.add(txtSubtotal);

        panel.add(btnAgregarDetalle);
        panel.add(btnQuitarDetalle);
        panel.add(btnRegistrarCompra);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnLimpiar);

        panel.add(scrollTabla);
        panel.add(lblTotal);
        panel.add(txtTotal);

        add(panel);
    }
    
    //Metodos
    private void cargarProveedores() {
        cboProveedor.removeAllItems();
        listaProveedores = controladorProveedor.listarProveedores();

        for (Proveedor p : listaProveedores) {
            cboProveedor.addItem(p.getRazonSocial());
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

    private Proveedor obtenerProveedorSeleccionado() {
        int i = cboProveedor.getSelectedIndex();
        if (i >= 0 && listaProveedores != null && i < listaProveedores.size()) {
            return listaProveedores.get(i);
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
            double precio = Double.parseDouble(txtPrecioCompra.getText().trim());
            double subtotal = cantidad * precio;

            DetalleCompra detalle = new DetalleCompra();
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setPrecioCompra(precio);
            detalle.setSubtotal(subtotal);

            compraActual.getDetallesCompra().add(detalle);

            modeloTabla.addRow(new Object[]{
                producto.getNombre(),
                cantidad,
                precio,
                subtotal
            });

            calcularTotal();

            txtCantidad.setText("");
            txtPrecioCompra.setText("");
            txtSubtotal.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese cantidad y precio válidos");
        }
    }

    private void quitarDetalle() {
        int fila = tablaDetalleCompra.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un detalle");
            return;
        }

        compraActual.getDetallesCompra().remove(fila);
        modeloTabla.removeRow(fila);
        calcularTotal();
    }

    private void calcularTotal() {
        double total = 0;

        for (DetalleCompra d : compraActual.getDetallesCompra()) {
            total += d.getSubtotal();
        }

        txtTotal.setText(String.valueOf(total));
    }

    private void registrarCompra() {
        try {
            if (!validarCompra()) {
                return;
            }
            Proveedor proveedor = obtenerProveedorSeleccionado();
            Empleado empleado = obtenerEmpleadoSeleccionado();

            if (proveedor == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un proveedor");
                return;
            }

            if (empleado == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un empleado");
                return;
            }

            if (compraActual.getDetallesCompra().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Agregue productos a la compra");
                return;
            }

            compraActual.setProveedor(proveedor);
            compraActual.setEmpleado(empleado);
            compraActual.setFecha(new Date());
            compraActual.setTotal(Double.parseDouble(txtTotal.getText()));

            if (controlador.registrarCompra(compraActual)) {
                JOptionPane.showMessageDialog(this, "Compra registrada correctamente");
                limpiar();
                cargarProductos();
                listar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar la compra");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al registrar compra");
        }
    }

    private void buscar() {
        try {
            int idCompra = Integer.parseInt(txtIdCompra.getText().trim());
    
            Compra compra = controlador.buscarCompra(idCompra);

            if (compra != null) {
                txtFecha.setText(String.valueOf(compra.getFecha()));
                txtTotal.setText(String.valueOf(compra.getTotal()));

                if (compra.getProveedor() != null) {
                    cboProveedor.setSelectedItem(compra.getProveedor().getRazonSocial());
                }

                if (compra.getEmpleado() != null) {
                    cboEmpleado.setSelectedItem(compra.getEmpleado().getNombre());
                }

                modeloTabla.setRowCount(0);

                for (DetalleCompra d : compra.getDetallesCompra()) {
                    modeloTabla.addRow(new Object[]{
                        d.getProducto().getNombre(),
                        d.getCantidad(),
                        d.getPrecioCompra(),
                        d.getSubtotal()
                    });
                }

            } else {
                JOptionPane.showMessageDialog(this, "Compra no encontrada");
            }
    
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido");
        }
    }

    private void listar() {
        modeloCompras.setRowCount(0);

        List<Compra> lista = controlador.listarCompras();

        for (Compra c : lista) {
            modeloCompras.addRow(new Object[]{
                c.getIdCompra(),
                c.getFecha(),
                c.getProveedor() != null ? c.getProveedor().getRazonSocial() : "",
                c.getEmpleado() != null ? c.getEmpleado().getNombre() : "",
                c.getTotal()
            });
        }
    }    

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

        if (Validaciones.estaVacio(txtPrecioCompra.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el precio de compra");
            txtPrecioCompra.requestFocus();
            return false;
        }

        if (!Validaciones.decimalValido(txtPrecioCompra.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El precio debe ser numérico");
            txtPrecioCompra.requestFocus();
            return false;
        }

        if (Double.parseDouble(txtPrecioCompra.getText().trim()) <= 0) {
            JOptionPane.showMessageDialog(this, "El precio debe ser mayor que cero");
            txtPrecioCompra.requestFocus();
            return false;
        }
        return true;
    }

    private boolean validarCompra() {
        if (cboProveedor.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un proveedor");
            cboProveedor.requestFocus();
            return false;
        }

        if (cboEmpleado.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            cboEmpleado.requestFocus();
            return false;
        }

        if (compraActual.getDetallesCompra().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agregue al menos un producto a la compra");
            return false;
        }
        return true;
    }
    
    private void limpiar() {
        txtIdCompra.setText("");
        txtFecha.setText("");
        txtCantidad.setText("");
        txtPrecioCompra.setText("");
        txtSubtotal.setText("");
        txtTotal.setText("");
    
        if (cboProveedor.getItemCount() > 0) cboProveedor.setSelectedIndex(0);
        if (cboEmpleado.getItemCount() > 0) cboEmpleado.setSelectedIndex(0);
        if (cboProducto.getItemCount() > 0) cboProducto.setSelectedIndex(0);
    
        compraActual = new Compra();

        txtIdCompra.requestFocus();
    }
}

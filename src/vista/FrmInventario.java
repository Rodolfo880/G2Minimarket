/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorInventario;
import controlador.ControladorProducto;
import modelo.Inventario;
import modelo.Producto;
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
public class FrmInventario extends JInternalFrame{
    private ControladorInventario controlador = new ControladorInventario();
    private ControladorProducto controladorProducto = new ControladorProducto();
    private List<Producto> listaProductos;

    private JLabel lblTitulo, lblIdInventario, lblProducto, lblStockActual;
    private JLabel lblStockMinimo, lblUbicacion, lblFechaActualizacion, lblEstado;

    private JTextField txtIdInventario, txtStockActual, txtStockMinimo;
    private JTextField txtUbicacion, txtFechaActualizacion;

    private JComboBox<String> cboProducto, cboEstado;

    private JButton btnRegistrar, btnActualizar, btnEliminar, btnBuscar;
    private JButton btnListar, btnLimpiar;

    private JTable tablaInventario;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;

    public FrmInventario() {
        iniciarComponentes();
          cargarProductos();
          listar();
    }

    private void iniciarComponentes() {

        setTitle("Gestión de Inventario");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE INVENTARIO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(340, 15, 350, 30);

        lblIdInventario = new JLabel("ID Inventario:");
        lblIdInventario.setBounds(40, 80, 130, 25);
        txtIdInventario = new JTextField();
        txtIdInventario.setBounds(170, 80, 170, 25);

        lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(380, 80, 120, 25);
        cboProducto = new JComboBox<>();
        cboProducto.addItem("Seleccione");
        cboProducto.addItem("Arroz");
        cboProducto.addItem("Azúcar");
        cboProducto.addItem("Leche");
        cboProducto.addItem("Aceite");
        cboProducto.setBounds(500, 80, 250, 25);

        lblStockActual = new JLabel("Stock Actual:");
        lblStockActual.setBounds(40, 125, 130, 25);
        txtStockActual = new JTextField();
        txtStockActual.setBounds(170, 125, 170, 25);

        lblStockMinimo = new JLabel("Stock Mínimo:");
        lblStockMinimo.setBounds(380, 125, 130, 25);
        txtStockMinimo = new JTextField();
        txtStockMinimo.setBounds(500, 125, 170, 25);

        lblUbicacion = new JLabel("Ubicación:");
        lblUbicacion.setBounds(40, 170, 130, 25);
        txtUbicacion = new JTextField();
        txtUbicacion.setBounds(170, 170, 300, 25);

        lblFechaActualizacion = new JLabel("Fecha Actualización:");
        lblFechaActualizacion.setBounds(500, 170, 150, 25);
        txtFechaActualizacion = new JTextField();
        txtFechaActualizacion.setBounds(650, 170, 170, 25);
        txtFechaActualizacion.setToolTipText("Formato: dd/MM/yyyy");

        lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(40, 215, 130, 25);
        cboEstado = new JComboBox<>();
        cboEstado.addItem("Normal");
        cboEstado.addItem("Stock bajo");
        cboEstado.addItem("Sin stock");
        cboEstado.setBounds(170, 215, 170, 25);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(180, 270, 110, 30);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(300, 270, 110, 30);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(420, 270, 110, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(540, 270, 110, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(660, 270, 90, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(760, 270, 100, 30);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID Inventario");
        modeloTabla.addColumn("Producto");
        modeloTabla.addColumn("Stock Actual");
        modeloTabla.addColumn("Stock Mínimo");
        modeloTabla.addColumn("Ubicación");
        modeloTabla.addColumn("Fecha Actualización");
        modeloTabla.addColumn("Estado");

        tablaInventario = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaInventario);
        scrollTabla.setBounds(40, 330, 900, 200);

        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblIdInventario);
        panel.add(txtIdInventario);
        panel.add(lblProducto);
        panel.add(cboProducto);
        panel.add(lblStockActual);
        panel.add(txtStockActual);
        panel.add(lblStockMinimo);
        panel.add(txtStockMinimo);
        panel.add(lblUbicacion);
        panel.add(txtUbicacion);
        panel.add(lblFechaActualizacion);
        panel.add(txtFechaActualizacion);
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

        private void cargarProductos() {
        cboProducto.removeAllItems();
        listaProductos = controladorProducto.listarProductos();

        for (Producto pro : listaProductos) {
            cboProducto.addItem(pro.getNombre());
        }
    }

    private Producto obtenerProductoSeleccionado() {
        int index = cboProducto.getSelectedIndex();
        
        if (index >= 0 && listaProductos != null && index < listaProductos.size()) {
            return listaProductos.get(index);
        }
        return null;
    }

    private Inventario leerDatos() throws Exception {
        Inventario inv = new Inventario();

        inv.setStockActual(Integer.parseInt(txtStockActual.getText().trim()));
        inv.setStockMinimo(Integer.parseInt(txtStockMinimo.getText().trim()));
        inv.setUbicacion(txtUbicacion.getText().trim());
        inv.setEstado(cboEstado.getSelectedItem().toString());

        if (!txtFechaActualizacion.getText().trim().isEmpty()) {
            java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("dd/MM/yyyy");
            inv.setFechaActualizacion(formato.parse(txtFechaActualizacion.getText().trim()));
        } else {
            inv.setFechaActualizacion(new java.util.Date());
        }

        return inv;
    }

    private void registrar() {
        try {
            if (!validarCampos()) {
                return;
            } 
            Producto pro = obtenerProductoSeleccionado();

            if (pro == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un producto");
                return;
            }

            Inventario inv = leerDatos();

            if (controlador.registrarInventario(inv, pro.getIdProducto())) {
                JOptionPane.showMessageDialog(this, "Inventario registrado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar inventario");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Revise los datos ingresados");
        }
    }

    private void actualizar() {
        try {
            if (!validarCampos()) {
                return;
            }
            
            if (txtIdInventario.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Busque primero un inventario");
                return;
            }

            Producto pro = obtenerProductoSeleccionado();

            if (pro == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un producto");
                return;
            }

            Inventario inv = leerDatos();
            inv.setIdInventario(Integer.parseInt(txtIdInventario.getText().trim()));

            if (controlador.actualizarInventario(inv, pro.getIdProducto())) {
                JOptionPane.showMessageDialog(this, "Inventario actualizado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar inventario");
            }

            } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Revise los datos ingresados");
        }
    }

      //Validaciones para btn r y g
    private boolean validarCampos() {

        if (cboProducto.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto");
            cboProducto.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtStockActual.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el stock actual");
            txtStockActual.requestFocus();
            return false;
        }

        if (!Validaciones.enteroValido(txtStockActual.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El stock actual debe ser numérico");
            txtStockActual.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtStockMinimo.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el stock mínimo");
            txtStockMinimo.requestFocus();
            return false;
        }

        if (!Validaciones.enteroValido(txtStockMinimo.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El stock mínimo debe ser numérico");
            txtStockMinimo.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtUbicacion.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la ubicación");
            txtUbicacion.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtFechaActualizacion.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la fecha de actualización");
            txtFechaActualizacion.requestFocus();
            return false;
        }

        if (!Validaciones.fechaValida(txtFechaActualizacion.getText().trim())) {
            JOptionPane.showMessageDialog(this, "La fecha debe tener formato dd/MM/yyyy");
            txtFechaActualizacion.requestFocus();
            return false;
        }
        return true;
    }
      
    private void eliminar() {
        if (txtIdInventario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero un inventario");
            return;
        }

        int op = JOptionPane.showConfirmDialog(
            this,
            "¿Desea eliminar este inventario?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION
        );

        if (op == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtIdInventario.getText().trim());

            if (controlador.eliminarInventario(id)) {
                JOptionPane.showMessageDialog(this, "Inventario eliminado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar inventario");
            }
        }
    }

    private void buscar() {
        if (txtIdInventario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el ID del inventario");
            return;
        }

        int id = Integer.parseInt(txtIdInventario.getText().trim());
        Inventario inv = controlador.buscarPorId(id);

        if (inv != null) {
            txtStockActual.setText(String.valueOf(inv.getStockActual()));
            txtStockMinimo.setText(String.valueOf(inv.getStockMinimo()));
            txtUbicacion.setText(inv.getUbicacion());
            txtFechaActualizacion.setText(new java.text.SimpleDateFormat("dd/MM/yyyy").format(inv.getFechaActualizacion()));
            cboEstado.setSelectedItem(inv.getEstado());

            if (!inv.getProductos().isEmpty()) {
                cboProducto.setSelectedItem(inv.getProductos().get(0).getNombre());
            }

        } else {
            JOptionPane.showMessageDialog(this, "Inventario no encontrado");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);

        List<Inventario> lista = controlador.listarInventario();

        for (Inventario inv : lista) {
            String producto = "";

            if (!inv.getProductos().isEmpty()) {
                producto = inv.getProductos().get(0).getNombre();
            }

            modeloTabla.addRow(new Object[]{
            inv.getIdInventario(),
            producto,
            inv.getStockActual(),
            inv.getStockMinimo(),
            inv.getUbicacion(),
            inv.getFechaActualizacion(),
            inv.getEstado()
            });
        }
    }

    private void limpiar() {
        txtIdInventario.setText("");
        txtStockActual.setText("");
        txtStockMinimo.setText("");
        txtUbicacion.setText("");
        txtFechaActualizacion.setText("");

        if (cboProducto.getItemCount() > 0) {
            cboProducto.setSelectedIndex(0);
        }

        cboEstado.setSelectedIndex(0);
        txtIdInventario.requestFocus();
    }
}

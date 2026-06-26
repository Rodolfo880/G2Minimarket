/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorProducto;
import controlador.ControladorCategoria;
import modelo.Producto;
import modelo.Categoria;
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
public class FrmProducto extends JInternalFrame{
    private ControladorProducto controlador = new ControladorProducto();
    private ControladorCategoria controladorCategoria = new ControladorCategoria();
    private List<Categoria> listaCategorias;

    private JLabel lblTitulo, lblIdProducto, lblCodigo, lblNombre, lblMarca;
    private JLabel lblCategoria, lblPrecioCompra, lblPrecioVenta, lblStock;
    private JLabel lblStockMinimo, lblEstado;

    private JTextField txtIdProducto, txtCodigo, txtNombre, txtMarca;
    private JTextField txtPrecioCompra, txtPrecioVenta, txtStock, txtStockMinimo;

    private JComboBox<String> cboCategoria, cboEstado;

    private JButton btnRegistrar, btnActualizar, btnEliminar, btnBuscar;
    private JButton btnListar, btnLimpiar;

    private JTable tablaProducto;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla;

    public FrmProducto() {
        iniciarComponentes();
           cargarCategorias();
           listar();
    }

    private void iniciarComponentes() {
        setTitle("Gestión de Productos");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE PRODUCTOS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(390, 15, 320, 30);

        lblIdProducto = new JLabel("ID Producto:");
        lblIdProducto.setBounds(30, 70, 120, 25);
        txtIdProducto = new JTextField();
        txtIdProducto.setBounds(160, 70, 170, 25);

        lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(370, 70, 120, 25);
        txtCodigo = new JTextField();
        txtCodigo.setBounds(490, 70, 180, 25);

        lblCategoria = new JLabel("Categoría:");
        lblCategoria.setBounds(700, 70, 120, 25);
        cboCategoria = new JComboBox<>();
        cboCategoria.addItem("Seleccione");
        cboCategoria.addItem("Abarrotes");
        cboCategoria.addItem("Bebidas");
        cboCategoria.addItem("Limpieza");
        cboCategoria.addItem("Lácteos");
        cboCategoria.addItem("Golosinas");
        cboCategoria.setBounds(820, 70, 180, 25);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 110, 120, 25);
        txtNombre = new JTextField();
        txtNombre.setBounds(160, 110, 250, 25);

        lblMarca = new JLabel("Marca:");
        lblMarca.setBounds(440, 110, 120, 25);
        txtMarca = new JTextField();
        txtMarca.setBounds(560, 110, 180, 25);

        lblPrecioCompra = new JLabel("Precio Compra:");
        lblPrecioCompra.setBounds(30, 150, 120, 25);
        txtPrecioCompra = new JTextField();
        txtPrecioCompra.setBounds(160, 150, 180, 25);

        lblPrecioVenta = new JLabel("Precio Venta:");
        lblPrecioVenta.setBounds(370, 150, 120, 25);
        txtPrecioVenta = new JTextField();
        txtPrecioVenta.setBounds(490, 150, 180, 25);

        lblStock = new JLabel("Stock:");
        lblStock.setBounds(700, 150, 120, 25);
        txtStock = new JTextField();
        txtStock.setBounds(820, 150, 180, 25);

        lblStockMinimo = new JLabel("Stock Mínimo:");
        lblStockMinimo.setBounds(30, 190, 120, 25);
        txtStockMinimo = new JTextField();
        txtStockMinimo.setBounds(160, 190, 180, 25);

        lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(370, 190, 120, 25);
        cboEstado = new JComboBox<>();
        cboEstado.addItem("Activo");
        cboEstado.addItem("Inactivo");
        cboEstado.setBounds(490, 190, 180, 25);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(230, 250, 110, 30);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(350, 250, 110, 30);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(470, 250, 110, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(590, 250, 110, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(710, 250, 90, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(810, 250, 100, 30);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Código");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Marca");
        modeloTabla.addColumn("Categoría");
        modeloTabla.addColumn("Precio Compra");
        modeloTabla.addColumn("Precio Venta");
        modeloTabla.addColumn("Stock");
        modeloTabla.addColumn("Stock Mínimo");
        modeloTabla.addColumn("Estado");

        tablaProducto = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaProducto);
        scrollTabla.setBounds(30, 320, 990, 270);

        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblIdProducto);
        panel.add(txtIdProducto);
        panel.add(lblCodigo);
        panel.add(txtCodigo);
        panel.add(lblCategoria);
        panel.add(cboCategoria);
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(lblMarca);
        panel.add(txtMarca);
        panel.add(lblPrecioCompra);
        panel.add(txtPrecioCompra);
        panel.add(lblPrecioVenta);
        panel.add(txtPrecioVenta);
        panel.add(lblStock);
        panel.add(txtStock);
        panel.add(lblStockMinimo);
        panel.add(txtStockMinimo);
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
    
    private void cargarCategorias() {
        cboCategoria.removeAllItems();
        listaCategorias = controladorCategoria.listarCategorias();

        for (Categoria cat : listaCategorias) {
            cboCategoria.addItem(cat.getNombre());
        }
    }

    private Categoria obtenerCategoriaSeleccionada() {
        int index = cboCategoria.getSelectedIndex();

        if (index >= 0 && listaCategorias != null && index < listaCategorias.size()) {
            return listaCategorias.get(index);
        }

        return null;
    }

    private Producto leerDatos() {
        Producto pro = new Producto();

        pro.setCodigo(txtCodigo.getText().trim());
        pro.setNombre(txtNombre.getText().trim());
        pro.setMarca(txtMarca.getText().trim());
        pro.setPrecioCompra(Double.parseDouble(txtPrecioCompra.getText().trim()));
        pro.setPrecioVenta(Double.parseDouble(txtPrecioVenta.getText().trim()));
        pro.setStock(Integer.parseInt(txtStock.getText().trim()));
        pro.setStockMinimo(Integer.parseInt(txtStockMinimo.getText().trim()));
        pro.setEstado(cboEstado.getSelectedItem().toString().equals("Activo"));
        pro.setCategoria(obtenerCategoriaSeleccionada());

        return pro;
    }

    private void registrar() {
        try {
            if (!validarCampos()) {
               return;
            }
            Producto pro = leerDatos();

            if (pro.getCategoria() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione una categoría");
                return;
            }

            if (controlador.registrarProducto(pro)) {
                JOptionPane.showMessageDialog(this, "Producto registrado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar el producto");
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
            if (txtIdProducto.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Busque primero un producto");
                return;
            }

            Producto pro = leerDatos();
            pro.setIdProducto(Integer.parseInt(txtIdProducto.getText().trim()));

            if (controlador.actualizarProducto(pro)) {
                JOptionPane.showMessageDialog(this, "Producto actualizado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar el producto");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Revise los datos ingresados");
        }
    }

    //Validaciones para btn r y g
    private boolean validarCampos() {

        if (Validaciones.estaVacio(txtCodigo.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el código del producto");
            txtCodigo.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtNombre.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre del producto");
            txtNombre.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtMarca.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la marca");
            txtMarca.requestFocus();
            return false;
        }

        if (cboCategoria.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una categoría");
            cboCategoria.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtPrecioCompra.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el precio de compra");
            txtPrecioCompra.requestFocus();
            return false;
        }

        if (!Validaciones.decimalValido(txtPrecioCompra.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El precio de compra debe ser numérico");
            txtPrecioCompra.requestFocus();
            return false;
        }

        if (Double.parseDouble(txtPrecioCompra.getText().trim()) <= 0) {
            JOptionPane.showMessageDialog(this, "El precio de compra debe ser mayor que cero");
            txtPrecioCompra.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtPrecioVenta.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el precio de venta");
            txtPrecioVenta.requestFocus();
            return false;
        }

        if (!Validaciones.decimalValido(txtPrecioVenta.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El precio de venta debe ser numérico");
            txtPrecioVenta.requestFocus();
            return false;
        }    

        if (Double.parseDouble(txtPrecioVenta.getText().trim()) <= 0) {
            JOptionPane.showMessageDialog(this, "El precio de venta debe ser mayor que cero");
            txtPrecioVenta.requestFocus();
            return false;
        }    

        if (Double.parseDouble(txtPrecioVenta.getText().trim())
                <= Double.parseDouble(txtPrecioCompra.getText().trim())) {
    
            JOptionPane.showMessageDialog(this,
                "El precio de venta debe ser mayor que el precio de compra");

            txtPrecioVenta.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtStock.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el stock");
            txtStock.requestFocus();
            return false;
        }

        if (!Validaciones.enteroValido(txtStock.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El stock debe ser numérico");
            txtStock.requestFocus();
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

        return true;
    }
     
    private void eliminar() {
        if (txtIdProducto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero un producto");
            return;
        }

        int op = JOptionPane.showConfirmDialog(
                this,
            "¿Desea eliminar este producto?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION
        );

        if (op == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtIdProducto.getText().trim());

            if (controlador.eliminarProducto(id)) {
                JOptionPane.showMessageDialog(this, "Producto eliminado correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el producto");
            }
        }
    }

    private void buscar() {
        String codigo = txtCodigo.getText().trim();
    
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el código del producto");
            txtCodigo.requestFocus();
            return;
        }

        Producto pro = controlador.buscarPorCodigo(codigo);

        if (pro != null) {
            txtIdProducto.setText(String.valueOf(pro.getIdProducto()));
            txtCodigo.setText(pro.getCodigo());
            txtNombre.setText(pro.getNombre());
            txtMarca.setText(pro.getMarca());
            txtPrecioCompra.setText(String.valueOf(pro.getPrecioCompra()));
            txtPrecioVenta.setText(String.valueOf(pro.getPrecioVenta()));
            txtStock.setText(String.valueOf(pro.getStock()));
            txtStockMinimo.setText(String.valueOf(pro.getStockMinimo()));
            cboEstado.setSelectedItem(pro.isEstado() ? "Activo" : "Inactivo");

            if (pro.getCategoria() != null) {
                cboCategoria.setSelectedItem(pro.getCategoria().getNombre());
            }

        } else {
            JOptionPane.showMessageDialog(this, "Producto no encontrado");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);
    
        List<Producto> lista = controlador.listarProductos();

        for (Producto pro : lista) {
            modeloTabla.addRow(new Object[]{
                pro.getIdProducto(),
                pro.getCodigo(),
                pro.getNombre(),
                pro.getMarca(),
                pro.getCategoria() != null ? pro.getCategoria().getNombre() : "",
                pro.getPrecioCompra(),
                pro.getPrecioVenta(),
                pro.getStock(),
                pro.getStockMinimo(),
                pro.isEstado() ? "Activo" : "Inactivo"
            });
        }
    }

    private void limpiar() {
        txtIdProducto.setText("");
        txtCodigo.setText("");
        txtNombre.setText("");
        txtMarca.setText("");
        txtPrecioCompra.setText("");
        txtPrecioVenta.setText("");
        txtStock.setText("");
        txtStockMinimo.setText("");
    
        if (cboCategoria.getItemCount() > 0) {
            cboCategoria.setSelectedIndex(0);
        }

        cboEstado.setSelectedIndex(0);
        txtCodigo.requestFocus();
    }    
}

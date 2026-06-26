/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import util.Validaciones;

import controlador.ControladorCategoria;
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
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UCF20429
 */
public class FrmCategoria extends JInternalFrame{
    
    private ControladorCategoria controlador = new ControladorCategoria();
    
    private JLabel lblTitulo, lblIdCategoria, lblNombre, lblDescripcion, lblEstado;

    private JTextField txtIdCategoria, txtNombre;
    private JTextArea txtDescripcion;
    private JComboBox<String> cboEstado;

    private JButton btnRegistrar, btnActualizar, btnEliminar, btnBuscar;
    private JButton btnListar, btnLimpiar;

    private JTable tablaCategoria;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollTabla, scrollDescripcion;

    public FrmCategoria() {
        iniciarComponentes();
        listar();
    }

    private void iniciarComponentes() {
        setTitle("Gestión de Categorías");
        setSize(1050, 650);
        setClosable(true);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("GESTIÓN DE CATEGORÍAS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBounds(280, 15, 320, 30);

        lblIdCategoria = new JLabel("ID Categoría:");
        lblIdCategoria.setBounds(40, 80, 120, 25);
        txtIdCategoria = new JTextField();
        txtIdCategoria.setBounds(160, 80, 170, 25);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(380, 80, 120, 25);
        txtNombre = new JTextField();
        txtNombre.setBounds(500, 80, 250, 25);

        lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(40, 125, 120, 25);
        txtDescripcion = new JTextArea();
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);

        scrollDescripcion = new JScrollPane(txtDescripcion);
        scrollDescripcion.setBounds(160, 125, 590, 70);

        lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(40, 215, 120, 25);
        cboEstado = new JComboBox<>();
        cboEstado.addItem("Activo");
        cboEstado.addItem("Inactivo");
        cboEstado.setBounds(160, 215, 170, 25);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(40, 270, 110, 30);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(160, 270, 110, 30);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(280, 270, 110, 30);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(400, 270, 110, 30);

        btnListar = new JButton("Listar");
        btnListar.setBounds(520, 270, 90, 30);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(620, 270, 100, 30);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID Categoría");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Descripción");
        modeloTabla.addColumn("Estado");

        tablaCategoria = new JTable(modeloTabla);
        scrollTabla = new JScrollPane(tablaCategoria);
        scrollTabla.setBounds(40, 330, 760, 170);

        btnRegistrar.addActionListener(e -> registrar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());
        btnListar.addActionListener(e -> listar());
        btnLimpiar.addActionListener(e -> limpiar());

        panel.add(lblTitulo);
        panel.add(lblIdCategoria);
        panel.add(txtIdCategoria);
        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(lblDescripcion);
        panel.add(scrollDescripcion);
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

    
    //Metodos
    private Categoria leerDatos() {
        Categoria cat = new Categoria();

        cat.setNombre(txtNombre.getText().trim());
        cat.setDescripcion(txtDescripcion.getText().trim());
        cat.setEstado(cboEstado.getSelectedItem().toString().equals("Activo"));

        return cat;
    }

    private void registrar() {
        if (!validarCampos()) {
            return;
        }
        Categoria cat = leerDatos();
    
        if (cat.getNombre().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre de la categoría");
            txtNombre.requestFocus();
            return;
        }

        if (controlador.registrarCategoria(cat)) {
            JOptionPane.showMessageDialog(this, "Categoría registrada correctamente");
            listar();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar la categoría");
        }
    }

    private void actualizar() {
        if (!validarCampos()) {
            return;
        }
        if (txtIdCategoria.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero una categoría");
            return;
        }

        Categoria cat = leerDatos();
        cat.setIdCategoria(Integer.parseInt(txtIdCategoria.getText().trim()));
    
        if (controlador.actualizarCategoria(cat)) {
            JOptionPane.showMessageDialog(this, "Categoría actualizada correctamente");
            listar();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar la categoría");
        }
    }

    //Validaciones para btn r y g
    private boolean validarCampos() {

        if (Validaciones.estaVacio(txtNombre.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre de la categoría");
            txtNombre.requestFocus();
            return false;
        }
    
        if (!Validaciones.soloLetras(txtNombre.getText().trim())) {
            JOptionPane.showMessageDialog(this, "El nombre de la categoría solo debe contener letras");
            txtNombre.requestFocus();
            return false;
        }

        if (Validaciones.estaVacio(txtDescripcion.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese la descripción");
            txtDescripcion.requestFocus();
            return false;
        }

        return true;
    }

    private void eliminar() {
        if (txtIdCategoria.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero una categoría");
            return;
        }

        int op = JOptionPane.showConfirmDialog(
                this,
                "¿Desea eliminar esta categoría?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (op == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtIdCategoria.getText().trim());

            if (controlador.eliminarCategoria(id)) {
                JOptionPane.showMessageDialog(this, "Categoría eliminada correctamente");
                listar();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar la categoría");
            }
        }
    }

    private void buscar() {
        if (txtIdCategoria.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el ID de la categoría");
            txtIdCategoria.requestFocus();
            return;
        }

        int id = Integer.parseInt(txtIdCategoria.getText().trim());

        Categoria cat = controlador.buscarPorId(id);

        if (cat != null) {
            txtNombre.setText(cat.getNombre());
            txtDescripcion.setText(cat.getDescripcion());
            cboEstado.setSelectedItem(cat.isEstado() ? "Activo" : "Inactivo");
        } else {
            JOptionPane.showMessageDialog(this, "Categoría no encontrada");
        }
    }

    private void listar() {
        modeloTabla.setRowCount(0);

        List<Categoria> lista = controlador.listarCategorias();

        for (Categoria cat : lista) {
            modeloTabla.addRow(new Object[]{
                cat.getIdCategoria(),
                cat.getNombre(),
                cat.getDescripcion(),
                cat.isEstado() ? "Activo" : "Inactivo"
            });
        }
    }

    private void limpiar() {
        txtIdCategoria.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        cboEstado.setSelectedIndex(0);
        txtIdCategoria.requestFocus();
    }

}

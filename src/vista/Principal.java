/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.awt.BorderLayout;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

/**
 *
 * @author UCF20429
 */
public class Principal extends JFrame {
    private JDesktopPane escritorio;
    // Barra de menú
    private JMenuBar barraMenu;
    
    // Menús
    private JMenu menuMantenimiento;
    private JMenu menuProcesos;
    private JMenu menuReportes;
    private JMenu menuArchivo;

    // Opciones Archivo
    private JMenuItem itemCerrarSesion;
    private JMenuItem itemSalir;

    // Opciones Mantenimiento
    private JMenuItem itemEmpleado;
    private JMenuItem itemCliente;
    private JMenuItem itemProveedor;
    private JMenuItem itemCategoria;
    private JMenuItem itemProducto;
    private JMenuItem itemInventario;
    private JMenuItem itemUsuario;

    // Opciones Procesos
    private JMenuItem itemCompra;
    private JMenuItem itemVenta;
    private JMenuItem itemAsistencia;

    // Opciones Reportes
    private JMenuItem itemReporte;

    // Opciones Ayuda
    private JMenuItem itemAcerca;

    public Principal() {
        iniciarComponentes();
        setTitle("Sistema de Gestión de Minimarket");

        setSize(1200, 700);   // Ajusta el tamaño a tu gusto
        setResizable(false);
        setLocationRelativeTo(null); // Centrar la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
    }

    private void iniciarComponentes() {
        setTitle("Sistema de Gestión de Minimarket");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        escritorio = new JDesktopPane();
        crearMenu();
        add(escritorio, BorderLayout.CENTER);
    }
    
    private void abrirFormulario(JInternalFrame frm) {
        for (JInternalFrame frame : escritorio.getAllFrames()) {
            frame.dispose();
        }
        escritorio.add(frm);
        frm.setSize(escritorio.getWidth(), escritorio.getHeight());
        frm.setLocation(0, 0);
        frm.setVisible(true);
    }

    private void crearMenu() {
        barraMenu = new JMenuBar();
        menuMantenimiento = new JMenu("Mantenimiento");
        menuProcesos = new JMenu("Procesos");
        menuReportes = new JMenu("Reportes");
        menuArchivo = new JMenu("Archivo");

        // Mantenimiento
        itemEmpleado = new JMenuItem("Empleado");
        itemCliente = new JMenuItem("Cliente");
        itemProveedor = new JMenuItem("Proveedor");
        itemCategoria = new JMenuItem("Categoría");
        itemProducto = new JMenuItem("Producto");
        itemInventario = new JMenuItem("Inventario");
        itemUsuario = new JMenuItem("Usuario");

        // Procesos
        itemCompra = new JMenuItem("Compra");
        itemVenta = new JMenuItem("Venta");
        itemAsistencia = new JMenuItem("Asistencia");

        // Reportes
        itemReporte = new JMenuItem("Reportes");
        
        // Archivo
        itemCerrarSesion = new JMenuItem("Cerrar sesión");
        itemSalir = new JMenuItem("Salir");

        //ARCHIVO
        menuArchivo.add(itemCerrarSesion);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        //MANTENIMIENTO
        menuMantenimiento.add(itemEmpleado);
        menuMantenimiento.add(itemCliente);
        menuMantenimiento.add(itemProveedor);
        menuMantenimiento.add(itemCategoria);
        menuMantenimiento.add(itemProducto);
        menuMantenimiento.add(itemInventario);
        menuMantenimiento.add(itemUsuario);

        //PROCESOS
        menuProcesos.add(itemCompra);
        menuProcesos.add(itemVenta);
        menuProcesos.add(itemAsistencia);

        //REPORTES
        menuReportes.add(itemReporte);

        //........
        barraMenu.add(menuMantenimiento);
        barraMenu.add(menuProcesos);
        barraMenu.add(menuReportes);
        barraMenu.add(menuArchivo);
        setJMenuBar(barraMenu);
        eventos();
    }

    private void eventos() {
        itemSalir.addActionListener(e -> System.exit(0));
        itemCerrarSesion.addActionListener(e -> {
            Login login = new Login();
            login.setVisible(true);
            dispose();

        });

        itemEmpleado.addActionListener(e -> abrirEmpleado());
        itemCliente.addActionListener(e -> abrirCliente());
        itemProveedor.addActionListener(e -> abrirProveedor());
        itemCategoria.addActionListener(e -> abrirCategoria());
        itemProducto.addActionListener(e -> abrirProducto());
        itemInventario.addActionListener(e -> abrirInventario());
        itemUsuario.addActionListener(e -> abrirUsuario());
        itemCompra.addActionListener(e -> abrirCompra());
        itemVenta.addActionListener(e -> abrirVenta());
        itemAsistencia.addActionListener(e -> abrirAsistencia());
        itemReporte.addActionListener(e -> abrirReporte());

    }

    // MÉTODOS 
    private void abrirEmpleado() {
        abrirFormulario(new FrmEmpleado());
    }

    private void abrirCliente() {
        abrirFormulario(new FrmCliente());
    }

    private void abrirProveedor() {
        abrirFormulario(new FrmProveedor());
    }

    private void abrirCategoria() {
        abrirFormulario(new FrmCategoria());
    }

    private void abrirProducto() {
        abrirFormulario(new FrmProducto());
    }

    private void abrirInventario() {
        abrirFormulario(new FrmInventario());
    }

    private void abrirUsuario() {
        abrirFormulario(new FrmUsuario());
    }

    private void abrirCompra() {
        abrirFormulario(new FrmCompra());
    }

    private void abrirVenta() {
        abrirFormulario(new FrmVenta());
    }

    private void abrirAsistencia() {
        abrirFormulario(new FrmAsistencia());
    }

    private void abrirReporte() {
        abrirFormulario(new FrmReporte());
    }
}

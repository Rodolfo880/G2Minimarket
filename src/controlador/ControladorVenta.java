/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.VentaDAO;
import java.util.List;
import modelo.Venta;

/**
 *
 * @author USUARIO
 */
public class ControladorVenta {
    private VentaDAO ventaDAO;

    public ControladorVenta() {
        ventaDAO = new VentaDAO();
    }

    public boolean registrarVenta(Venta venta) {
        return ventaDAO.registrar(venta);
    }

    public boolean eliminarVenta(int idVenta) {
        return ventaDAO.eliminar(idVenta);
    }

    public Venta buscarVenta(int idVenta) {
        return ventaDAO.buscarPorId(idVenta);
    }

    public List<Venta> listarVentas() {
        return ventaDAO.listar();
    }
}

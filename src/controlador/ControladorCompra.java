/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.CompraDAO;
import java.util.List;
import modelo.Compra;

/**
 *
 * @author USUARIO
 */
public class ControladorCompra {
    private CompraDAO compraDAO;

    public ControladorCompra() {
        compraDAO = new CompraDAO();
    }

    public boolean registrarCompra(Compra compra) {
        return compraDAO.registrar(compra);
    }

    public boolean eliminarCompra(int idCompra) {
        return compraDAO.eliminar(idCompra);
    }

    public Compra buscarCompra(int idCompra) {
        return compraDAO.buscarPorId(idCompra);
    }

    public List<Compra> listarCompras() {
        return compraDAO.listar();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ProveedorDAO;
import modelo.Proveedor;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class ControladorProveedor {
    private ProveedorDAO proveedorDAO;

    public ControladorProveedor() {
        proveedorDAO = new ProveedorDAO();
    }

    public boolean registrarProveedor(Proveedor pro) {

        if (proveedorDAO.existeDocumento(pro.getNroDocumento())) {
            System.out.println("El documento ya está registrado");
            return false;
        }

        if (proveedorDAO.existeRuc(pro.getRuc())) {
            System.out.println("El RUC ya está registrado");
            return false;
        }

        return proveedorDAO.registrar(pro);
    }

    public boolean actualizarProveedor(Proveedor pro) {
        return proveedorDAO.actualizar(pro);
    }

    public boolean eliminarProveedor(int idPersona) {
        return proveedorDAO.eliminar(idPersona);
    }

    public Proveedor buscarPorDocumento(String nroDocumento) {
        return proveedorDAO.buscarPorDocumento(nroDocumento);
    }

    public Proveedor buscarPorRuc(String ruc) {
        return proveedorDAO.buscarPorRuc(ruc);
    }

    public List<Proveedor> listarProveedores() {
        return proveedorDAO.listar();
    }

    public boolean existeDocumento(String nroDocumento) {
        return proveedorDAO.existeDocumento(nroDocumento);
    }

    public boolean existeRuc(String ruc) {
        return proveedorDAO.existeRuc(ruc);
    }
}

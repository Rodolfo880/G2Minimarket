/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ClienteDAO;
import modelo.Cliente;

import java.util.List;
/**
 *
 * @author USUARIO
 */
public class ControladorCliente {
    private ClienteDAO clienteDAO;

    public ControladorCliente() {
        clienteDAO = new ClienteDAO();
    }

    public boolean registrarCliente(Cliente cli) {

        if (clienteDAO.existeDocumento(cli.getNroDocumento())) {
            System.out.println("El documento ya esta registrado");
            return false;
        }

        return clienteDAO.registrar(cli);
    }

    public boolean actualizarCliente(Cliente cli) {
        return clienteDAO.actualizar(cli);
    }

    public boolean eliminarCliente(int idPersona) {
        return clienteDAO.eliminar(idPersona);
    }

    public Cliente buscarPorDocumento(String nroDocumento) {
        return clienteDAO.buscarPorDocumento(nroDocumento);
    }

    public List<Cliente> listarClientes() {
        return clienteDAO.listar();
    }

    public boolean existeDocumento(String nroDocumento) {
        return clienteDAO.existeDocumento(nroDocumento);
    }  
}

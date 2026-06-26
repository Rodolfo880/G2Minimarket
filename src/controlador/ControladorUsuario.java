/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.UsuarioDAO;
import java.util.List;
import modelo.Usuario;

/**
 *
 * @author USUARIO
 */
public class ControladorUsuario {
    private UsuarioDAO usuarioDAO;

    public ControladorUsuario() {
        usuarioDAO = new UsuarioDAO();
    }

    public boolean registrarUsuario(Usuario usuario) {
        if (usuarioDAO.existeUsuario(usuario.getNombreUsuario())) {
            System.out.println("El nombre de usuario ya existe.");
            return false;
        }

        if (usuarioDAO.existeEmpleadoUsuario(usuario.getEmpleado().getIdPersona())) {
            System.out.println("El empleado ya tiene un usuario registrado.");
            return false;
        }

        return usuarioDAO.registrar(usuario);
    }

    public boolean actualizarUsuario(Usuario usuario) {
        return usuarioDAO.actualizar(usuario);
    }

    public boolean eliminarUsuario(int idUsuario) {
        return usuarioDAO.eliminar(idUsuario);
    }

    public Usuario buscarPorUsuario(String nombreUsuario) {
        return usuarioDAO.buscarPorUsuario(nombreUsuario);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioDAO.listar();
    }

    public boolean validarLogin(String usuario, String contrasena) {
        return usuarioDAO.validarLogin(usuario, contrasena);
    }

    public boolean existeUsuario(String nombreUsuario) {
        return usuarioDAO.existeUsuario(nombreUsuario);
    }
    
    public boolean existeEmpleadoUsuario(int idPersona) {
       return usuarioDAO.existeEmpleadoUsuario(idPersona);
    }
}

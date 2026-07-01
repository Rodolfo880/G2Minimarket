/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Usuario;
import modelo.Empleado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class UsuarioDAO {
    public boolean registrar(Usuario usu) {

        String sql = """
            INSERT INTO [Usuario]
            (idEmpleado, nombreUsuario, contrasena, rol, estado)
            VALUES (?, ?, ?, ?, ?)
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, obtenerIdEmpleado(cn, usu.getEmpleado().getIdPersona()));
            ps.setString(2, usu.getNombreUsuario());
            ps.setString(3, usu.getContrasena());
            ps.setString(4, usu.getRol());
            ps.setBoolean(5, usu.isEstado());

            ps.executeUpdate();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error registrar usuario: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Usuario usu) {

        String sql = """
            UPDATE Usuario SET
                idEmpleado = ?,
                nombreUsuario = ?,
                contrasena = ?,
                rol = ?,
                estado = ?
            WHERE idUsuario = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, obtenerIdEmpleado(cn, usu.getEmpleado().getIdPersona()));
            ps.setString(2, usu.getNombreUsuario());
            ps.setString(3, usu.getContrasena());
            ps.setString(4, usu.getRol());
            ps.setBoolean(5, usu.isEstado());
            ps.setInt(6, usu.getIdUsuario());

            ps.executeUpdate();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idUsuario) {

        String sql = "DELETE FROM Usuario WHERE idUsuario = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idUsuario);
            ps.executeUpdate();

            ConexionBD.cerrar(cn);
            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    public Usuario buscarPorUsuario(String nombreUsuario) {

        String sql = """
            SELECT
                u.idUsuario,
                u.nombreUsuario,
                u.contrasena,
                u.rol,
                u.estado,

                e.idEmpleado,
                e.codigoEmpleado,
                e.cargo,
                e.sueldo,

                p.idPersona,
                p.tipoDocumento,
                p.nroDocumento,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                p.telefono,
                p.correo,
                p.direccion
            FROM [Usuario] u
            INNER JOIN Empleado e ON u.idEmpleado = e.idEmpleado
            INNER JOIN Persona p ON e.idPersona = p.idPersona
            WHERE u.nombreUsuario = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nombreUsuario);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Empleado emp = new Empleado();
                emp.setIdPersona(rs.getInt("idPersona"));
                emp.setTipoDocumento(rs.getString("tipoDocumento"));
                emp.setNroDocumento(rs.getString("nroDocumento"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApPaterno(rs.getString("apPaterno"));
                emp.setApMaterno(rs.getString("apMaterno"));
                emp.setTelefono(rs.getString("telefono"));
                emp.setCorreo(rs.getString("correo"));
                emp.setDireccion(rs.getString("direccion"));
                emp.setCodigoEmpleado(rs.getString("codigoEmpleado"));
                emp.setCargo(rs.getString("cargo"));
                emp.setSueldo(rs.getDouble("sueldo"));

                Usuario usu = new Usuario();
                usu.setIdUsuario(rs.getInt("idUsuario"));
                usu.setNombreUsuario(rs.getString("nombreUsuario"));
                usu.setContrasena(rs.getString("contrasena"));
                usu.setRol(rs.getString("rol"));
                usu.setEstado(rs.getBoolean("estado"));
                usu.setEmpleado(emp);

                
                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);
                return usu;
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error buscar usuario: " + e.getMessage());
        }

        return null;
    }

    public boolean validarLogin(String usuario, String contrasena) {

        String sql = """
            SELECT COUNT(*)
            FROM Usuario
            WHERE nombreUsuario = ?
            AND contrasena = ?
            AND estado = 1
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean valido = rs.getInt(1) > 0;
                ConexionBD.cerrar(cn);
                return valido;
            }

            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error validar login: " + e.getMessage());
        }

        return false;
    }

    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        String sql = """
            SELECT
                u.idUsuario,
                u.nombreUsuario,
                u.contrasena,
                u.rol,
                u.estado,

                e.idEmpleado,
                e.codigoEmpleado,
                e.cargo,

                p.idPersona,
                p.nombre,
                p.apPaterno,
                p.apMaterno
            FROM Usuario u
            INNER JOIN Empleado e ON u.idEmpleado = e.idEmpleado
            INNER JOIN Persona p ON e.idPersona = p.idPersona
            ORDER BY u.idUsuario DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Empleado emp = new Empleado();
                emp.setIdPersona(rs.getInt("idPersona"));
                emp.setCodigoEmpleado(rs.getString("codigoEmpleado"));
                emp.setCargo(rs.getString("cargo"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApPaterno(rs.getString("apPaterno"));
                emp.setApMaterno(rs.getString("apMaterno"));

                Usuario usu = new Usuario();
                usu.setIdUsuario(rs.getInt("idUsuario"));
                usu.setNombreUsuario(rs.getString("nombreUsuario"));
                usu.setContrasena(rs.getString("contrasena"));
                usu.setRol(rs.getString("rol"));
                usu.setEstado(rs.getBoolean("estado"));
                usu.setEmpleado(emp);

                lista.add(usu);
            }

            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error listar usuarios: " + e.getMessage());
        }

        return lista;
    }

    public boolean existeUsuario(String nombreUsuario) {

        String sql = "SELECT COUNT(*) FROM Usuario WHERE nombreUsuario = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nombreUsuario);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean existe = rs.getInt(1) > 0;
                ConexionBD.cerrar(cn);
                return existe;
            }

            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error verificar usuario: " + e.getMessage());
        }

        return false;
    }
    
    private int obtenerIdEmpleado(Connection cn, int idPersona) throws SQLException {

        String sql = "SELECT idEmpleado FROM Empleado WHERE idPersona = ?";

        PreparedStatement ps = cn.prepareStatement(sql);
        ps.setInt(1, idPersona);
    
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int idEmpleado = rs.getInt("idEmpleado");
            rs.close();
            ps.close();
            return idEmpleado;
        }
        rs.close();
        ps.close();
        throw new SQLException("No se encontró el empleado.");
    }
    
    public boolean existeEmpleadoUsuario(int idPersona) {

        String sql = """
            SELECT COUNT(*)
            FROM Usuario u
            INNER JOIN Empleado e ON u.idEmpleado = e.idEmpleado
            WHERE e.idPersona = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
    
            ps.setInt(1, idPersona);
    
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean existe = rs.getInt(1) > 0;
                ConexionBD.cerrar(cn);
                return existe;
            }
            rs.close();
            ps.close();
    
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error verificar usuario empleado: " + e.getMessage());
        }

        return false;
    }
}

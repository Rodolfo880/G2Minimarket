/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class ClienteDAO {
    public boolean registrar(Cliente cli) {

        String sqlPersona = """
            INSERT INTO Persona
            (tipoDocumento, nroDocumento, nombre, apPaterno, apMaterno,
             fechaNacimiento, sexo, telefono, correo, direccion, estado)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        String sqlCliente = """
            INSERT INTO Cliente
            (idPersona, puntosAcumulados)
            VALUES (?, ?)
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psPersona = cn.prepareStatement(
                    sqlPersona,
                    Statement.RETURN_GENERATED_KEYS
            );

            psPersona.setString(1, cli.getTipoDocumento());
            psPersona.setString(2, cli.getNroDocumento());
            psPersona.setString(3, cli.getNombre());
            psPersona.setString(4, cli.getApPaterno());
            psPersona.setString(5, cli.getApMaterno());

            if (cli.getFechaNacimiento() != null) {
                psPersona.setDate(6, new java.sql.Date(cli.getFechaNacimiento().getTime()));
            } else {
                psPersona.setNull(6, Types.DATE);
            }

            psPersona.setString(7, cli.getSexo());
            psPersona.setString(8, cli.getTelefono());
            psPersona.setString(9, cli.getCorreo());
            psPersona.setString(10, cli.getDireccion());
            psPersona.setBoolean(11, cli.isEstado());

            psPersona.executeUpdate();

            ResultSet rs = psPersona.getGeneratedKeys();

            int idPersona = 0;

            if (rs.next()) {
                idPersona = rs.getInt(1);
            }

            PreparedStatement psCliente = cn.prepareStatement(sqlCliente);
            psCliente.setInt(1, idPersona);
            psCliente.setInt(2, cli.getPuntosAcumulados());

            psCliente.executeUpdate();

            rs.close();
            psPersona.close();
            psCliente.close();
            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback: " + ex.getMessage());
            }

            System.out.println("Error registrar cliente: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public boolean actualizar(Cliente cli) {

        String sqlPersona = """
            UPDATE Persona SET
                tipoDocumento = ?,
                nroDocumento = ?,
                nombre = ?,
                apPaterno = ?,
                apMaterno = ?,
                fechaNacimiento = ?,
                sexo = ?,
                telefono = ?,
                correo = ?,
                direccion = ?,
                estado = ?
            WHERE idPersona = ?
        """;

        String sqlCliente = """
            UPDATE Cliente SET
                puntosAcumulados = ?
            WHERE idPersona = ?
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psPersona = cn.prepareStatement(sqlPersona);

            psPersona.setString(1, cli.getTipoDocumento());
            psPersona.setString(2, cli.getNroDocumento());
            psPersona.setString(3, cli.getNombre());
            psPersona.setString(4, cli.getApPaterno());
            psPersona.setString(5, cli.getApMaterno());

            if (cli.getFechaNacimiento() != null) {
                psPersona.setDate(6, new java.sql.Date(cli.getFechaNacimiento().getTime()));
            } else {
                psPersona.setNull(6, Types.DATE);
            }

            psPersona.setString(7, cli.getSexo());
            psPersona.setString(8, cli.getTelefono());
            psPersona.setString(9, cli.getCorreo());
            psPersona.setString(10, cli.getDireccion());
            psPersona.setBoolean(11, cli.isEstado());
            psPersona.setInt(12, cli.getIdPersona());

            psPersona.executeUpdate();

            PreparedStatement psCliente = cn.prepareStatement(sqlCliente);
            psCliente.setInt(1, cli.getPuntosAcumulados());
            psCliente.setInt(2, cli.getIdPersona());

            psCliente.executeUpdate();

            psPersona.close();
            psCliente.close();
            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback: " + ex.getMessage());
            }

            System.out.println("Error actualizar cliente: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public boolean eliminar(int idPersona) {

        String sqlCliente = "DELETE FROM Cliente WHERE idPersona = ?";
        String sqlPersona = "DELETE FROM Persona WHERE idPersona = ?";

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psCliente = cn.prepareStatement(sqlCliente);
            psCliente.setInt(1, idPersona);
            psCliente.executeUpdate();

            PreparedStatement psPersona = cn.prepareStatement(sqlPersona);
            psPersona.setInt(1, idPersona);
            
            psPersona.executeUpdate();

            psCliente.close();
            psPersona.close();
            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback: " + ex.getMessage());
            }

            System.out.println("Error eliminar cliente: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public Cliente buscarPorDocumento(String nroDocumento) {
        String sql = """
            SELECT 
                p.idPersona,
                p.tipoDocumento,
                p.nroDocumento,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                p.fechaNacimiento,
                p.sexo,
                p.telefono,
                p.correo,
                p.direccion,
                p.estado,
                c.puntosAcumulados
            FROM Persona p
            INNER JOIN Cliente c ON p.idPersona = c.idPersona
            WHERE p.nroDocumento = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nroDocumento);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Cliente cli = new Cliente();

                cli.setIdPersona(rs.getInt("idPersona"));
                cli.setTipoDocumento(rs.getString("tipoDocumento"));
                cli.setNroDocumento(rs.getString("nroDocumento"));
                cli.setNombre(rs.getString("nombre"));
                cli.setApPaterno(rs.getString("apPaterno"));
                cli.setApMaterno(rs.getString("apMaterno"));
                cli.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                cli.setSexo(rs.getString("sexo"));
                cli.setTelefono(rs.getString("telefono"));
                cli.setCorreo(rs.getString("correo"));
                cli.setDireccion(rs.getString("direccion"));
                cli.setEstado(rs.getBoolean("estado"));
                cli.setPuntosAcumulados(rs.getInt("puntosAcumulados"));

                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);
                return cli;
            }
        } catch (SQLException e) {
            System.out.println("Error buscar cliente: " + e.getMessage());
        }
        return null;
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = """
            SELECT 
                p.idPersona,
                p.tipoDocumento,
                p.nroDocumento,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                p.fechaNacimiento,
                p.sexo,
                p.telefono,
                p.correo,
                p.direccion,
                p.estado,
                c.puntosAcumulados
            FROM Persona p
            INNER JOIN Cliente c ON p.idPersona = c.idPersona
            ORDER BY p.idPersona DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cliente cli = new Cliente();

                cli.setIdPersona(rs.getInt("idPersona"));
                cli.setTipoDocumento(rs.getString("tipoDocumento"));
                cli.setNroDocumento(rs.getString("nroDocumento"));
                cli.setNombre(rs.getString("nombre"));
                cli.setApPaterno(rs.getString("apPaterno"));
                cli.setApMaterno(rs.getString("apMaterno"));
                cli.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                cli.setSexo(rs.getString("sexo"));
                cli.setTelefono(rs.getString("telefono"));
                cli.setCorreo(rs.getString("correo"));
                cli.setDireccion(rs.getString("direccion"));
                cli.setEstado(rs.getBoolean("estado"));
                cli.setPuntosAcumulados(rs.getInt("puntosAcumulados"));

                lista.add(cli);
            }
            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);
        } catch (SQLException e) {
            System.out.println("Error listar clientes: " + e.getMessage());
        }
        return lista;
    }

    public boolean existeDocumento(String nroDocumento) {
        String sql = "SELECT COUNT(*) FROM Persona WHERE nroDocumento = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nroDocumento);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean existe = rs.getInt(1) > 0;

                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);
                                
                return existe;
            }
        } catch (SQLException e) {
            System.out.println("Error verificar documento cliente: " + e.getMessage());
        }
        return false;
    }
    
    public boolean tieneVentasAsociadas(int idPersona) {

        String sql = "SELECT COUNT(*) FROM Venta WHERE idCliente = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
    
            ps.setInt(1, idPersona);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean tieneVentas = rs.getInt(1) > 0;

                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);
    
                return tieneVentas;
            }

            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error verificar ventas del cliente: " + e.getMessage());
        }
    
        return false;
    }
    
    public boolean desactivar(int idPersona) {
        String sql = "UPDATE Persona SET estado = 0 WHERE idPersona = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idPersona);
            ps.executeUpdate();

            ps.close();
            ConexionBD.cerrar(cn);
    
            return true;

        } catch (SQLException e) {
            System.out.println("Error desactivar cliente: " + e.getMessage());
            return false;
        }
    }
}

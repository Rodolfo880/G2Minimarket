/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Proveedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class ProveedorDAO {
     public boolean registrar(Proveedor pro) {

        String sqlPersona = """
            INSERT INTO Persona
            (tipoDocumento, nroDocumento, nombre, apPaterno, apMaterno,
             fechaNacimiento, sexo, telefono, correo, direccion, estado)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        String sqlProveedor = """
            INSERT INTO Proveedor
            (idPersona, ruc, razonSocial, contacto)
            VALUES (?, ?, ?, ?)
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psPersona = cn.prepareStatement(
                    sqlPersona,
                    Statement.RETURN_GENERATED_KEYS
            );

            psPersona.setString(1, pro.getTipoDocumento());
            psPersona.setString(2, pro.getNroDocumento());
            psPersona.setString(3, pro.getNombre());
            psPersona.setString(4, pro.getApPaterno());
            psPersona.setString(5, pro.getApMaterno());

            if (pro.getFechaNacimiento() != null) {
                psPersona.setDate(6, new java.sql.Date(pro.getFechaNacimiento().getTime()));
            } else {
                psPersona.setNull(6, Types.DATE);
            }

            psPersona.setString(7, pro.getSexo());
            psPersona.setString(8, pro.getTelefono());
            psPersona.setString(9, pro.getCorreo());
            psPersona.setString(10, pro.getDireccion());
            psPersona.setBoolean(11, pro.isEstado());

            psPersona.executeUpdate();

            ResultSet rs = psPersona.getGeneratedKeys();
            int idPersona = 0;

            if (rs.next()) {
                idPersona = rs.getInt(1);
            }

            PreparedStatement psProveedor = cn.prepareStatement(sqlProveedor);
            psProveedor.setInt(1, idPersona);
            psProveedor.setString(2, pro.getRuc());
            psProveedor.setString(3, pro.getRazonSocial());
            psProveedor.setString(4, pro.getContacto());

            psProveedor.executeUpdate();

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

            System.out.println("Error registrar proveedor: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public boolean actualizar(Proveedor pro) {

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

        String sqlProveedor = """
            UPDATE Proveedor SET
                ruc = ?,
                razonSocial = ?,
                contacto = ?
            WHERE idPersona = ?
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psPersona = cn.prepareStatement(sqlPersona);

            psPersona.setString(1, pro.getTipoDocumento());
            psPersona.setString(2, pro.getNroDocumento());
            psPersona.setString(3, pro.getNombre());
            psPersona.setString(4, pro.getApPaterno());
            psPersona.setString(5, pro.getApMaterno());

            if (pro.getFechaNacimiento() != null) {
                psPersona.setDate(6, new java.sql.Date(pro.getFechaNacimiento().getTime()));
            } else {
                psPersona.setNull(6, Types.DATE);
            }

            psPersona.setString(7, pro.getSexo());
            psPersona.setString(8, pro.getTelefono());
            psPersona.setString(9, pro.getCorreo());
            psPersona.setString(10, pro.getDireccion());
            psPersona.setBoolean(11, pro.isEstado());
            psPersona.setInt(12, pro.getIdPersona());

            psPersona.executeUpdate();

            PreparedStatement psProveedor = cn.prepareStatement(sqlProveedor);
            psProveedor.setString(1, pro.getRuc());
            psProveedor.setString(2, pro.getRazonSocial());
            psProveedor.setString(3, pro.getContacto());
            psProveedor.setInt(4, pro.getIdPersona());

            psProveedor.executeUpdate();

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

            System.out.println("Error actualizar proveedor: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public boolean eliminar(int idPersona) {

        String sqlProveedor = "DELETE FROM Proveedor WHERE idPersona = ?";
        String sqlPersona = "DELETE FROM Persona WHERE idPersona = ?";

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psProveedor = cn.prepareStatement(sqlProveedor);
            psProveedor.setInt(1, idPersona);
            psProveedor.executeUpdate();

            PreparedStatement psPersona = cn.prepareStatement(sqlPersona);
            psPersona.setInt(1, idPersona);
            psPersona.executeUpdate();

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

            System.out.println("Error eliminar proveedor: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public Proveedor buscarPorDocumento(String nroDocumento) {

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
                pr.ruc,
                pr.razonSocial,
                pr.contacto
            FROM Persona p
            INNER JOIN Proveedor pr ON p.idPersona = pr.idPersona
            WHERE p.nroDocumento = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nroDocumento);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Proveedor pro = new Proveedor();

                pro.setIdPersona(rs.getInt("idPersona"));
                pro.setTipoDocumento(rs.getString("tipoDocumento"));
                pro.setNroDocumento(rs.getString("nroDocumento"));
                pro.setNombre(rs.getString("nombre"));
                pro.setApPaterno(rs.getString("apPaterno"));
                pro.setApMaterno(rs.getString("apMaterno"));
                pro.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                pro.setSexo(rs.getString("sexo"));
                pro.setTelefono(rs.getString("telefono"));
                pro.setCorreo(rs.getString("correo"));
                pro.setDireccion(rs.getString("direccion"));
                pro.setEstado(rs.getBoolean("estado"));

                pro.setRuc(rs.getString("ruc"));
                pro.setRazonSocial(rs.getString("razonSocial"));
                pro.setContacto(rs.getString("contacto"));

                return pro;
            }

        } catch (SQLException e) {
            System.out.println("Error buscar proveedor: " + e.getMessage());
        }

        return null;
    }

    public Proveedor buscarPorRuc(String ruc) {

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
                pr.ruc,
                pr.razonSocial,
                pr.contacto
            FROM Persona p
            INNER JOIN Proveedor pr ON p.idPersona = pr.idPersona
            WHERE pr.ruc = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, ruc);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Proveedor pro = new Proveedor();

                pro.setIdPersona(rs.getInt("idPersona"));
                pro.setTipoDocumento(rs.getString("tipoDocumento"));
                pro.setNroDocumento(rs.getString("nroDocumento"));
                pro.setNombre(rs.getString("nombre"));
                pro.setApPaterno(rs.getString("apPaterno"));
                pro.setApMaterno(rs.getString("apMaterno"));
                pro.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                pro.setSexo(rs.getString("sexo"));
                pro.setTelefono(rs.getString("telefono"));
                pro.setCorreo(rs.getString("correo"));
                pro.setDireccion(rs.getString("direccion"));
                pro.setEstado(rs.getBoolean("estado"));

                pro.setRuc(rs.getString("ruc"));
                pro.setRazonSocial(rs.getString("razonSocial"));
                pro.setContacto(rs.getString("contacto"));

                return pro;
            }

        } catch (SQLException e) {
            System.out.println("Error buscar proveedor por RUC: " + e.getMessage());
        }

        return null;
    }

    public List<Proveedor> listar() {

        List<Proveedor> lista = new ArrayList<>();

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
                pr.ruc,
                pr.razonSocial,
                pr.contacto
            FROM Persona p
            INNER JOIN Proveedor pr ON p.idPersona = pr.idPersona
            ORDER BY p.idPersona DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Proveedor pro = new Proveedor();

                pro.setIdPersona(rs.getInt("idPersona"));
                pro.setTipoDocumento(rs.getString("tipoDocumento"));
                pro.setNroDocumento(rs.getString("nroDocumento"));
                pro.setNombre(rs.getString("nombre"));
                pro.setApPaterno(rs.getString("apPaterno"));
                pro.setApMaterno(rs.getString("apMaterno"));
                pro.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                pro.setSexo(rs.getString("sexo"));
                pro.setTelefono(rs.getString("telefono"));
                pro.setCorreo(rs.getString("correo"));
                pro.setDireccion(rs.getString("direccion"));
                pro.setEstado(rs.getBoolean("estado"));

                pro.setRuc(rs.getString("ruc"));
                pro.setRazonSocial(rs.getString("razonSocial"));
                pro.setContacto(rs.getString("contacto"));

                lista.add(pro);
            }

        } catch (SQLException e) {
            System.out.println("Error listar proveedores: " + e.getMessage());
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
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error verificar documento proveedor: " + e.getMessage());
        }

        return false;
    }

    public boolean existeRuc(String ruc) {

        String sql = "SELECT COUNT(*) FROM Proveedor WHERE ruc = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, ruc);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error verificar RUC proveedor: " + e.getMessage());
        }

        return false;
    }
}

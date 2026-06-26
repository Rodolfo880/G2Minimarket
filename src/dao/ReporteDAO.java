/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class ReporteDAO {
    public boolean registrar(Reporte reporte) {

        String sqlReporte = """
            INSERT INTO Reporte
            (idEmpleado, idInventario, fechaInicio, fechaFin, tipoReporte, descripcion, total)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        String sqlReporteVenta = """
            INSERT INTO ReporteVenta
            (idReporte, idVenta)
            VALUES (?, ?)
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            int idEmpleado = obtenerIdEmpleado(cn, reporte.getEmpleado().getIdPersona());

            PreparedStatement psReporte = cn.prepareStatement(
                    sqlReporte,
                    Statement.RETURN_GENERATED_KEYS
            );

            psReporte.setInt(1, idEmpleado);

            if (reporte.getInventario() != null) {
                psReporte.setInt(2, reporte.getInventario().getIdInventario());
            } else {
                psReporte.setNull(2, Types.INTEGER);
            }

            psReporte.setDate(3, new java.sql.Date(reporte.getFechaInicio().getTime()));
            psReporte.setDate(4, new java.sql.Date(reporte.getFechaFin().getTime()));
            psReporte.setString(5, reporte.getTipoReporte());
            psReporte.setString(6, reporte.getDescripcion());
            psReporte.setDouble(7, reporte.getTotal());

            psReporte.executeUpdate();

            ResultSet rs = psReporte.getGeneratedKeys();

            int idReporte = 0;

            if (rs.next()) {
                idReporte = rs.getInt(1);
            }

            PreparedStatement psReporteVenta = cn.prepareStatement(sqlReporteVenta);

            for (Venta venta : reporte.getVentas()) {
                psReporteVenta.setInt(1, idReporte);
                psReporteVenta.setInt(2, venta.getIdVenta());
                psReporteVenta.executeUpdate();
            }

            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback reporte: " + ex.getMessage());
            }

            System.out.println("Error registrar reporte: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public boolean actualizar(Reporte reporte) {

        String sql = """
            UPDATE Reporte SET
                idEmpleado = ?,
                idInventario = ?,
                fechaInicio = ?,
                fechaFin = ?,
                tipoReporte = ?,
                descripcion = ?,
                total = ?
            WHERE idReporte = ?
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();

            int idEmpleado = obtenerIdEmpleado(cn, reporte.getEmpleado().getIdPersona());

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idEmpleado);

            if (reporte.getInventario() != null) {
                ps.setInt(2, reporte.getInventario().getIdInventario());
            } else {
                ps.setNull(2, Types.INTEGER);
            }

            ps.setDate(3, new java.sql.Date(reporte.getFechaInicio().getTime()));
            ps.setDate(4, new java.sql.Date(reporte.getFechaFin().getTime()));
            ps.setString(5, reporte.getTipoReporte());
            ps.setString(6, reporte.getDescripcion());
            ps.setDouble(7, reporte.getTotal());
            ps.setInt(8, reporte.getIdReporte());

            ps.executeUpdate();

            ConexionBD.cerrar(cn);
            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizar reporte: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idReporte) {

        String sqlReporteVenta = "DELETE FROM ReporteVenta WHERE idReporte = ?";
        String sqlReporte = "DELETE FROM Reporte WHERE idReporte = ?";

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psReporteVenta = cn.prepareStatement(sqlReporteVenta);
            psReporteVenta.setInt(1, idReporte);
            psReporteVenta.executeUpdate();

            PreparedStatement psReporte = cn.prepareStatement(sqlReporte);
            psReporte.setInt(1, idReporte);
            psReporte.executeUpdate();

            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback eliminar reporte: " + ex.getMessage());
            }

            System.out.println("Error eliminar reporte: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public Reporte buscarPorId(int idReporte) {

        String sql = """
            SELECT
                r.idReporte,
                r.fechaInicio,
                r.fechaFin,
                r.tipoReporte,
                r.descripcion,
                r.total,

                p.idPersona,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                e.codigoEmpleado,

                i.idInventario,
                i.estado AS estadoInventario
            FROM Reporte r
            INNER JOIN Empleado e ON r.idEmpleado = e.idEmpleado
            INNER JOIN Persona p ON e.idPersona = p.idPersona
            LEFT JOIN Inventario i ON r.idInventario = i.idInventario
            WHERE r.idReporte = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idReporte);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Empleado empleado = new Empleado();
                empleado.setIdPersona(rs.getInt("idPersona"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setApPaterno(rs.getString("apPaterno"));
                empleado.setApMaterno(rs.getString("apMaterno"));
                empleado.setCodigoEmpleado(rs.getString("codigoEmpleado"));

                Inventario inventario = null;

                int idInventario = rs.getInt("idInventario");
                if (!rs.wasNull()) {
                    inventario = new Inventario();
                    inventario.setIdInventario(idInventario);
                    inventario.setEstado(rs.getString("estadoInventario"));
                }

                Reporte reporte = new Reporte();
                reporte.setIdReporte(rs.getInt("idReporte"));
                reporte.setFechaInicio(rs.getDate("fechaInicio"));
                reporte.setFechaFin(rs.getDate("fechaFin"));
                reporte.setTipoReporte(rs.getString("tipoReporte"));
                reporte.setDescripcion(rs.getString("descripcion"));
                reporte.setTotal(rs.getDouble("total"));
                reporte.setEmpleado(empleado);
                reporte.setInventario(inventario);

                ConexionBD.cerrar(cn);
                return reporte;
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error buscar reporte: " + e.getMessage());
        }

        return null;
    }

    public List<Reporte> listar() {

        List<Reporte> lista = new ArrayList<>();

        String sql = """
            SELECT
                r.idReporte,
                r.fechaInicio,
                r.fechaFin,
                r.tipoReporte,
                r.descripcion,
                r.total,

                p.idPersona,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                e.codigoEmpleado,

                i.idInventario,
                i.estado AS estadoInventario
            FROM Reporte r
            INNER JOIN Empleado e ON r.idEmpleado = e.idEmpleado
            INNER JOIN Persona p ON e.idPersona = p.idPersona
            LEFT JOIN Inventario i ON r.idInventario = i.idInventario
            ORDER BY r.idReporte DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Empleado empleado = new Empleado();
                empleado.setIdPersona(rs.getInt("idPersona"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setApPaterno(rs.getString("apPaterno"));
                empleado.setApMaterno(rs.getString("apMaterno"));
                empleado.setCodigoEmpleado(rs.getString("codigoEmpleado"));

                Inventario inventario = null;

                int idInventario = rs.getInt("idInventario");
                if (!rs.wasNull()) {
                    inventario = new Inventario();
                    inventario.setIdInventario(idInventario);
                    inventario.setEstado(rs.getString("estadoInventario"));
                }

                Reporte reporte = new Reporte();
                reporte.setIdReporte(rs.getInt("idReporte"));
                reporte.setFechaInicio(rs.getDate("fechaInicio"));
                reporte.setFechaFin(rs.getDate("fechaFin"));
                reporte.setTipoReporte(rs.getString("tipoReporte"));
                reporte.setDescripcion(rs.getString("descripcion"));
                reporte.setTotal(rs.getDouble("total"));
                reporte.setEmpleado(empleado);
                reporte.setInventario(inventario);

                lista.add(reporte);
            }
            ConexionBD.cerrar(cn);
        } catch (SQLException e) {
            System.out.println("Error listar reportes: " + e.getMessage());
        }

        return lista;
    }

    private int obtenerIdEmpleado(Connection cn, int idPersona) throws SQLException {

        String sql = "SELECT idEmpleado FROM Empleado WHERE idPersona = ?";
        PreparedStatement ps = cn.prepareStatement(sql);
        ps.setInt(1, idPersona);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt("idEmpleado");
        }
        throw new SQLException("No se encontró el empleado.");
    }
}

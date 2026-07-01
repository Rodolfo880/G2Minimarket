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
public class VentaDAO {
   public boolean registrar(Venta venta) {

        String sqlVenta = """
            INSERT INTO Venta
            (idCliente, idEmpleado, fecha, hora, subtotal, igv, total)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        String sqlDetalle = """
            INSERT INTO DetalleVenta
            (idVenta, idProducto, cantidad, precioUnitario, subtotal)
            VALUES (?, ?, ?, ?, ?)
        """;

        String sqlActualizarStock = """
            UPDATE Producto
            SET stock = stock - ?
            WHERE idProducto = ?
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            int idCliente = obtenerIdCliente(cn, venta.getCliente().getIdPersona());
            int idEmpleado = obtenerIdEmpleado(cn, venta.getEmpleado().getIdPersona());

            PreparedStatement psVenta = cn.prepareStatement(
                    sqlVenta,
                    Statement.RETURN_GENERATED_KEYS
            );

            psVenta.setInt(1, idCliente);
            psVenta.setInt(2, idEmpleado);

            if (venta.getFecha() != null) {
                psVenta.setDate(3, new java.sql.Date(venta.getFecha().getTime()));
            } else {
                psVenta.setDate(3, new java.sql.Date(System.currentTimeMillis()));
            }

            psVenta.setTime(4, Time.valueOf(venta.getHora()));
            psVenta.setDouble(5, venta.getSubtotal());
            psVenta.setDouble(6, venta.getIgv());
            psVenta.setDouble(7, venta.getTotal());

            psVenta.executeUpdate();

            ResultSet rs = psVenta.getGeneratedKeys();

            int idVenta = 0;

            if (rs.next()) {
                idVenta = rs.getInt(1);
            }

            PreparedStatement psDetalle = cn.prepareStatement(sqlDetalle);
            PreparedStatement psStock = cn.prepareStatement(sqlActualizarStock);

            for (DetalleVenta detalle : venta.getDetallesVenta()) {

                psDetalle.setInt(1, idVenta);
                psDetalle.setInt(2, detalle.getProducto().getIdProducto());
                psDetalle.setInt(3, detalle.getCantidad());
                psDetalle.setDouble(4, detalle.getPrecioUnitario());
                psDetalle.setDouble(5, detalle.getSubtotal());
                psDetalle.executeUpdate();

                psStock.setInt(1, detalle.getCantidad());
                psStock.setInt(2, detalle.getProducto().getIdProducto());
                psStock.executeUpdate();
            }

            rs.close();
            psVenta.close();
            psDetalle.close();
            psStock.close();
            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback venta: " + ex.getMessage());
            }

            System.out.println("Error registrar venta: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public List<Venta> listar() {

        List<Venta> lista = new ArrayList<>();

        String sql = """
            SELECT
                v.idVenta,
                v.fecha,
                v.hora,
                v.subtotal,
                v.igv,
                v.total,

                pCli.idPersona AS idPersonaCliente,
                pCli.nombre AS nombreCliente,
                pCli.apPaterno AS apPaternoCliente,
                pCli.apMaterno AS apMaternoCliente,
                c.puntosAcumulados,

                pEmp.idPersona AS idPersonaEmpleado,
                pEmp.nombre AS nombreEmpleado,
                pEmp.apPaterno AS apPaternoEmpleado,
                pEmp.apMaterno AS apMaternoEmpleado,
                e.codigoEmpleado
            FROM Venta v
            INNER JOIN Cliente c ON v.idCliente = c.idCliente
            INNER JOIN Persona pCli ON c.idPersona = pCli.idPersona
            INNER JOIN Empleado e ON v.idEmpleado = e.idEmpleado
            INNER JOIN Persona pEmp ON e.idPersona = pEmp.idPersona
            ORDER BY v.idVenta DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Cliente cliente = new Cliente();
                cliente.setIdPersona(rs.getInt("idPersonaCliente"));
                cliente.setNombre(rs.getString("nombreCliente"));
                cliente.setApPaterno(rs.getString("apPaternoCliente"));
                cliente.setApMaterno(rs.getString("apMaternoCliente"));
                cliente.setPuntosAcumulados(rs.getInt("puntosAcumulados"));

                Empleado empleado = new Empleado();
                empleado.setIdPersona(rs.getInt("idPersonaEmpleado"));
                empleado.setNombre(rs.getString("nombreEmpleado"));
                empleado.setApPaterno(rs.getString("apPaternoEmpleado"));
                empleado.setApMaterno(rs.getString("apMaternoEmpleado"));
                empleado.setCodigoEmpleado(rs.getString("codigoEmpleado"));

                Venta venta = new Venta();
                venta.setIdVenta(rs.getInt("idVenta"));
                venta.setFecha(rs.getDate("fecha"));
                venta.setHora(rs.getTime("hora").toString());
                venta.setSubtotal(rs.getDouble("subtotal"));
                venta.setIgv(rs.getDouble("igv"));
                venta.setTotal(rs.getDouble("total"));
                venta.setCliente(cliente);
                venta.setEmpleado(empleado);

                lista.add(venta);
            }
            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error listar ventas: " + e.getMessage());
        }

        return lista;
    }

    public Venta buscarPorId(int idVenta) {

        String sqlVenta = """
            SELECT
                v.idVenta,
                v.fecha,
                v.hora,
                v.subtotal,
                v.igv,
                v.total,

                pCli.idPersona AS idPersonaCliente,
                pCli.nombre AS nombreCliente,
                pCli.apPaterno AS apPaternoCliente,
                pCli.apMaterno AS apMaternoCliente,
                c.puntosAcumulados,

                pEmp.idPersona AS idPersonaEmpleado,
                pEmp.nombre AS nombreEmpleado,
                pEmp.apPaterno AS apPaternoEmpleado,
                pEmp.apMaterno AS apMaternoEmpleado,
                e.codigoEmpleado
            FROM Venta v
            INNER JOIN Cliente c ON v.idCliente = c.idCliente
            INNER JOIN Persona pCli ON c.idPersona = pCli.idPersona
            INNER JOIN Empleado e ON v.idEmpleado = e.idEmpleado
            INNER JOIN Persona pEmp ON e.idPersona = pEmp.idPersona
            WHERE v.idVenta = ?
        """;

        String sqlDetalle = """
            SELECT
                dv.idDetalleVenta,
                dv.cantidad,
                dv.precioUnitario,
                dv.subtotal,

                p.idProducto,
                p.codigo,
                p.nombre,
                p.marca
            FROM DetalleVenta dv
            INNER JOIN Producto p ON dv.idProducto = p.idProducto
            WHERE dv.idVenta = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();

            PreparedStatement psVenta = cn.prepareStatement(sqlVenta);
            psVenta.setInt(1, idVenta);

            ResultSet rsVenta = psVenta.executeQuery();

            if (rsVenta.next()) {

                Cliente cliente = new Cliente();
                cliente.setIdPersona(rsVenta.getInt("idPersonaCliente"));
                cliente.setNombre(rsVenta.getString("nombreCliente"));
                cliente.setApPaterno(rsVenta.getString("apPaternoCliente"));
                cliente.setApMaterno(rsVenta.getString("apMaternoCliente"));
                cliente.setPuntosAcumulados(rsVenta.getInt("puntosAcumulados"));

                Empleado empleado = new Empleado();
                empleado.setIdPersona(rsVenta.getInt("idPersonaEmpleado"));
                empleado.setNombre(rsVenta.getString("nombreEmpleado"));
                empleado.setApPaterno(rsVenta.getString("apPaternoEmpleado"));
                empleado.setApMaterno(rsVenta.getString("apMaternoEmpleado"));
                empleado.setCodigoEmpleado(rsVenta.getString("codigoEmpleado"));

                Venta venta = new Venta();
                venta.setIdVenta(rsVenta.getInt("idVenta"));
                venta.setFecha(rsVenta.getDate("fecha"));
                venta.setHora(rsVenta.getTime("hora").toString());
                venta.setSubtotal(rsVenta.getDouble("subtotal"));
                venta.setIgv(rsVenta.getDouble("igv"));
                venta.setTotal(rsVenta.getDouble("total"));
                venta.setCliente(cliente);
                venta.setEmpleado(empleado);

                PreparedStatement psDetalle = cn.prepareStatement(sqlDetalle);
                psDetalle.setInt(1, idVenta);

                ResultSet rsDetalle = psDetalle.executeQuery();

                while (rsDetalle.next()) {

                    Producto producto = new Producto();
                    producto.setIdProducto(rsDetalle.getInt("idProducto"));
                    producto.setCodigo(rsDetalle.getString("codigo"));
                    producto.setNombre(rsDetalle.getString("nombre"));
                    producto.setMarca(rsDetalle.getString("marca"));

                    DetalleVenta detalle = new DetalleVenta();
                    detalle.setIdDetalleVenta(rsDetalle.getInt("idDetalleVenta"));
                    detalle.setCantidad(rsDetalle.getInt("cantidad"));
                    detalle.setPrecioUnitario(rsDetalle.getDouble("precioUnitario"));
                    detalle.setProducto(producto);

                    venta.getDetallesVenta().add(detalle);
                }

                rsDetalle.close();
                psDetalle.close();
                
                rsVenta.close();
                psVenta.close();
                ConexionBD.cerrar(cn);
                return venta;
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error buscar venta: " + e.getMessage());
        }
        return null;
    }

    public boolean eliminar(int idVenta) {

        String sqlDetalle = "DELETE FROM DetalleVenta WHERE idVenta = ?";
        String sqlVenta = "DELETE FROM Venta WHERE idVenta = ?";

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psDetalle = cn.prepareStatement(sqlDetalle);
            psDetalle.setInt(1, idVenta);
            psDetalle.executeUpdate();

            PreparedStatement psVenta = cn.prepareStatement(sqlVenta);
            psVenta.setInt(1, idVenta);
            psVenta.executeUpdate();

            psDetalle.close();
            psVenta.close();
            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback eliminar venta: " + ex.getMessage());
            }

            System.out.println("Error eliminar venta: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    private int obtenerIdCliente(Connection cn, int idPersona) throws SQLException {
        String sql = "SELECT idCliente FROM Cliente WHERE idPersona = ?";

        PreparedStatement ps = cn.prepareStatement(sql);
        ps.setInt(1, idPersona);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int idCliente = rs.getInt("idCliente");
            
            rs.close();
            ps.close();
            return idCliente;
        }
        rs.close();
        ps.close();
        throw new SQLException("No se encontró el cliente.");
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
}

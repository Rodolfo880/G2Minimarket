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
public class CompraDAO {
    public boolean registrar(Compra compra) {

        String sqlCompra = """
            INSERT INTO Compra (idProveedor, idEmpleado, fecha, total)
            VALUES (?, ?, ?, ?)
        """;

        String sqlDetalle = """
            INSERT INTO DetalleCompra
            (idCompra, idProducto, cantidad, precioCompra, subtotal)
            VALUES (?, ?, ?, ?, ?)
        """;

        String sqlActualizarStock = """
            UPDATE Producto
            SET stock = stock + ?
            WHERE idProducto = ?
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            int idProveedor = obtenerIdProveedor(cn, compra.getProveedor().getIdPersona());
            int idEmpleado = obtenerIdEmpleado(cn, compra.getEmpleado().getIdPersona());

            PreparedStatement psCompra = cn.prepareStatement(
                    sqlCompra,
                    Statement.RETURN_GENERATED_KEYS
            );

            psCompra.setInt(1, idProveedor);
            psCompra.setInt(2, idEmpleado);

            if (compra.getFecha() != null) {
                psCompra.setDate(3, new java.sql.Date(compra.getFecha().getTime()));
            } else {
                psCompra.setDate(3, new java.sql.Date(System.currentTimeMillis()));
            }

            psCompra.setDouble(4, compra.getTotal());
            psCompra.executeUpdate();

            ResultSet rs = psCompra.getGeneratedKeys();

            int idCompra = 0;

            if (rs.next()) {
                idCompra = rs.getInt(1);
            }

            PreparedStatement psDetalle = cn.prepareStatement(sqlDetalle);
            PreparedStatement psStock = cn.prepareStatement(sqlActualizarStock);

            for (DetalleCompra detalle : compra.getDetallesCompra()) {

                psDetalle.setInt(1, idCompra);
                psDetalle.setInt(2, detalle.getProducto().getIdProducto());
                psDetalle.setInt(3, detalle.getCantidad());
                psDetalle.setDouble(4, detalle.getPrecioCompra());
                psDetalle.setDouble(5, detalle.getSubtotal());
                psDetalle.executeUpdate();

                psStock.setInt(1, detalle.getCantidad());
                psStock.setInt(2, detalle.getProducto().getIdProducto());
                psStock.executeUpdate();
            }
            rs.close();
            psCompra.close();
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
                System.out.println("Error rollback compra: " + ex.getMessage());
            }

            System.out.println("Error registrar compra: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public List<Compra> listar() {
        List<Compra> lista = new ArrayList<>();

        String sql = """
            SELECT
                c.idCompra,
                c.fecha,
                c.total,

                pProv.idPersona AS idPersonaProveedor,
                pProv.nombre AS nombreProveedor,
                pr.ruc,
                pr.razonSocial,

                pEmp.idPersona AS idPersonaEmpleado,
                pEmp.nombre AS nombreEmpleado,
                e.codigoEmpleado
            FROM Compra c
            INNER JOIN Proveedor pr ON c.idProveedor = pr.idProveedor
            INNER JOIN Persona pProv ON pr.idPersona = pProv.idPersona
            INNER JOIN Empleado e ON c.idEmpleado = e.idEmpleado
            INNER JOIN Persona pEmp ON e.idPersona = pEmp.idPersona
            ORDER BY c.idCompra DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Proveedor proveedor = new Proveedor();
                proveedor.setIdPersona(rs.getInt("idPersonaProveedor"));
                proveedor.setNombre(rs.getString("nombreProveedor"));
                proveedor.setRuc(rs.getString("ruc"));
                proveedor.setRazonSocial(rs.getString("razonSocial"));

                Empleado empleado = new Empleado();
                empleado.setIdPersona(rs.getInt("idPersonaEmpleado"));
                empleado.setNombre(rs.getString("nombreEmpleado"));
                empleado.setCodigoEmpleado(rs.getString("codigoEmpleado"));

                Compra compra = new Compra();
                compra.setIdCompra(rs.getInt("idCompra"));
                compra.setFecha(rs.getDate("fecha"));
                compra.setTotal(rs.getDouble("total"));
                compra.setProveedor(proveedor);
                compra.setEmpleado(empleado);

                lista.add(compra);
            }
            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);
            
        } catch (SQLException e) {
            System.out.println("Error listar compras: " + e.getMessage());
        }

        return lista;
    }

    public Compra buscarPorId(int idCompra) {

        String sqlCompra = """
            SELECT
                c.idCompra,
                c.fecha,
                c.total,

                pProv.idPersona AS idPersonaProveedor,
                pProv.nombre AS nombreProveedor,
                pr.ruc,
                pr.razonSocial,

                pEmp.idPersona AS idPersonaEmpleado,
                pEmp.nombre AS nombreEmpleado,
                e.codigoEmpleado
            FROM Compra c
            INNER JOIN Proveedor pr ON c.idProveedor = pr.idProveedor
            INNER JOIN Persona pProv ON pr.idPersona = pProv.idPersona
            INNER JOIN Empleado e ON c.idEmpleado = e.idEmpleado
            INNER JOIN Persona pEmp ON e.idPersona = pEmp.idPersona
            WHERE c.idCompra = ?
        """;

        String sqlDetalle = """
            SELECT
                dc.idDetalleCompra,
                dc.cantidad,
                dc.precioCompra,
                dc.subtotal,

                p.idProducto,
                p.codigo,
                p.nombre,
                p.marca
            FROM DetalleCompra dc
            INNER JOIN Producto p ON dc.idProducto = p.idProducto
            WHERE dc.idCompra = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();

            PreparedStatement psCompra = cn.prepareStatement(sqlCompra);
            psCompra.setInt(1, idCompra);

            ResultSet rsCompra = psCompra.executeQuery();

            if (rsCompra.next()) {

                Proveedor proveedor = new Proveedor();
                proveedor.setIdPersona(rsCompra.getInt("idPersonaProveedor"));
                proveedor.setNombre(rsCompra.getString("nombreProveedor"));
                proveedor.setRuc(rsCompra.getString("ruc"));
                proveedor.setRazonSocial(rsCompra.getString("razonSocial"));

                Empleado empleado = new Empleado();
                empleado.setIdPersona(rsCompra.getInt("idPersonaEmpleado"));
                empleado.setNombre(rsCompra.getString("nombreEmpleado"));
                empleado.setCodigoEmpleado(rsCompra.getString("codigoEmpleado"));

                Compra compra = new Compra();
                compra.setIdCompra(rsCompra.getInt("idCompra"));
                compra.setFecha(rsCompra.getDate("fecha"));
                compra.setTotal(rsCompra.getDouble("total"));
                compra.setProveedor(proveedor);
                compra.setEmpleado(empleado);

                PreparedStatement psDetalle = cn.prepareStatement(sqlDetalle);
                psDetalle.setInt(1, idCompra);

                ResultSet rsDetalle = psDetalle.executeQuery();

                while (rsDetalle.next()) {

                    Producto producto = new Producto();
                    producto.setIdProducto(rsDetalle.getInt("idProducto"));
                    producto.setCodigo(rsDetalle.getString("codigo"));
                    producto.setNombre(rsDetalle.getString("nombre"));
                    producto.setMarca(rsDetalle.getString("marca"));

                    DetalleCompra detalle = new DetalleCompra();
                    detalle.setIdDetalleCompra(rsDetalle.getInt("idDetalleCompra"));
                    detalle.setCantidad(rsDetalle.getInt("cantidad"));
                    detalle.setPrecioCompra(rsDetalle.getDouble("precioCompra"));
                    detalle.setProducto(producto);

                    compra.getDetallesCompra().add(detalle);
                }
                rsDetalle.close();
                psDetalle.close();

                rsCompra.close();
                psCompra.close();

                ConexionBD.cerrar(cn);
                return compra;
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error buscar compra: " + e.getMessage());
        }

        return null;
    }

    public boolean eliminar(int idCompra) {

        String sqlDetalle = "DELETE FROM DetalleCompra WHERE idCompra = ?";
        String sqlCompra = "DELETE FROM Compra WHERE idCompra = ?";

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psDetalle = cn.prepareStatement(sqlDetalle);
            psDetalle.setInt(1, idCompra);
            psDetalle.executeUpdate();

            PreparedStatement psCompra = cn.prepareStatement(sqlCompra);
            psCompra.setInt(1, idCompra);
            psCompra.executeUpdate();

            psDetalle.close();
            psCompra.close();
            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback eliminar compra: " + ex.getMessage());
            }

            System.out.println("Error eliminar compra: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    private int obtenerIdProveedor(Connection cn, int idPersona) throws SQLException {

        String sql = "SELECT idProveedor FROM Proveedor WHERE idPersona = ?";

        PreparedStatement ps = cn.prepareStatement(sql);
        ps.setInt(1, idPersona);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int idProveedor = rs.getInt("idProveedor");
            rs.close();
            ps.close();
            return idProveedor;

        }
        rs.close();
        ps.close();
        throw new SQLException("No se encontró el proveedor.");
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

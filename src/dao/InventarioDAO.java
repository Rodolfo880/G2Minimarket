/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Inventario;
import modelo.Producto;
import modelo.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class InventarioDAO {
    public boolean registrar(Inventario inv, int idProducto) {

        String sql = """
            INSERT INTO Inventario
            (idProducto, stockActual, stockMinimo, ubicacion, fechaActualizacion, estado)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idProducto);
            ps.setInt(2, inv.getStockActual());
            ps.setInt(3, inv.getStockMinimo());
            ps.setString(4, inv.getUbicacion());

            if (inv.getFechaActualizacion() != null) {
                ps.setTimestamp(5,new Timestamp(inv.getFechaActualizacion().getTime()));
            } else {
                ps.setTimestamp(5,new Timestamp(System.currentTimeMillis()));
            }
            ps.setString(6, inv.getEstado());

            ps.executeUpdate();
            ps.close();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error registrar inventario: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Inventario inv, int idProducto) {
        String sql = """
            UPDATE Inventario SET
                idProducto = ?,
                stockActual = ?,
                stockMinimo = ?,
                ubicacion = ?,
                fechaActualizacion = ?,
                estado = ?
            WHERE idInventario = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idProducto);
            ps.setInt(2, inv.getStockActual());
            ps.setInt(3, inv.getStockMinimo());
            ps.setString(4, inv.getUbicacion());

            if (inv.getFechaActualizacion() != null) {
                ps.setTimestamp(5,new java.sql.Timestamp(inv.getFechaActualizacion().getTime()));
            } else {
                ps.setTimestamp(5,
                new Timestamp(System.currentTimeMillis()));
            }

            ps.setString(6, inv.getEstado());
            ps.setInt(7, inv.getIdInventario());

            ps.executeUpdate();
            ps.close();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizar inventario: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idInventario) {
        String sql = "DELETE FROM Inventario WHERE idInventario = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idInventario);
            
            ps.executeUpdate();
            ps.close();
            ConexionBD.cerrar(cn);
            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminar inventario: " + e.getMessage());
            return false;
        }
    }

    public Inventario buscarPorId(int idInventario) {
        String sql = """
            SELECT
                i.idInventario,
                i.stockActual,
                i.stockMinimo,
                i.ubicacion,
                i.fechaActualizacion,
                i.estado,

                p.idProducto,
                p.codigo,
                p.nombre,
                p.marca,
                p.precioCompra,
                p.precioVenta,
                p.stock,
                p.stockMinimo AS stockMinimoProducto,
                p.estado AS estadoProducto,

                c.idCategoria,
                c.nombre AS nombreCategoria,
                c.descripcion,
                c.estado AS estadoCategoria
            FROM Inventario i
            INNER JOIN Producto p ON i.idProducto = p.idProducto
            INNER JOIN Categoria c ON p.idCategoria = c.idCategoria
            WHERE i.idInventario = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idInventario);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Categoria cat = new Categoria();
                cat.setIdCategoria(rs.getInt("idCategoria"));
                cat.setNombre(rs.getString("nombreCategoria"));
                cat.setDescripcion(rs.getString("descripcion"));
                cat.setEstado(rs.getBoolean("estadoCategoria"));

                Producto pro = new Producto();
                pro.setIdProducto(rs.getInt("idProducto"));
                pro.setCodigo(rs.getString("codigo"));
                pro.setNombre(rs.getString("nombre"));
                pro.setMarca(rs.getString("marca"));
                pro.setPrecioCompra(rs.getDouble("precioCompra"));
                pro.setPrecioVenta(rs.getDouble("precioVenta"));
                pro.setStock(rs.getInt("stock"));
                pro.setStockMinimo(rs.getInt("stockMinimoProducto"));
                pro.setEstado(rs.getBoolean("estadoProducto"));
                pro.setCategoria(cat);

                Inventario inv = new Inventario();
                inv.setIdInventario(rs.getInt("idInventario"));
                inv.setStockActual(rs.getInt("stockActual"));
                inv.setStockMinimo(rs.getInt("stockMinimo"));
                inv.setUbicacion(rs.getString("ubicacion"));
                inv.setFechaActualizacion(rs.getDate("fechaActualizacion"));
                inv.setEstado(rs.getString("estado"));

                inv.getProductos().add(pro);

                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);
                return inv;
            }
            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);
            
        } catch (SQLException e) {
            System.out.println("Error buscar inventario: " + e.getMessage());
        }
        return null;
    }

    public List<Inventario> listar() {
        List<Inventario> lista = new ArrayList<>();
        String sql = """
            SELECT
                i.idInventario,
                i.stockActual,
                i.stockMinimo,
                i.ubicacion,
                i.fechaActualizacion,
                i.estado,

                p.idProducto,
                p.codigo,
                p.nombre,
                p.marca,
                p.precioCompra,
                p.precioVenta,
                p.stock,
                p.stockMinimo AS stockMinimoProducto,
                p.estado AS estadoProducto,

                c.idCategoria,
                c.nombre AS nombreCategoria,
                c.descripcion,
                c.estado AS estadoCategoria
            FROM Inventario i
            INNER JOIN Producto p ON i.idProducto = p.idProducto
            INNER JOIN Categoria c ON p.idCategoria = c.idCategoria
            ORDER BY i.idInventario DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Categoria cat = new Categoria();
                cat.setIdCategoria(rs.getInt("idCategoria"));
                cat.setNombre(rs.getString("nombreCategoria"));
                cat.setDescripcion(rs.getString("descripcion"));
                cat.setEstado(rs.getBoolean("estadoCategoria"));

                Producto pro = new Producto();
                pro.setIdProducto(rs.getInt("idProducto"));
                pro.setCodigo(rs.getString("codigo"));
                pro.setNombre(rs.getString("nombre"));
                pro.setMarca(rs.getString("marca"));
                pro.setPrecioCompra(rs.getDouble("precioCompra"));
                pro.setPrecioVenta(rs.getDouble("precioVenta"));
                pro.setStock(rs.getInt("stock"));
                pro.setStockMinimo(rs.getInt("stockMinimoProducto"));
                pro.setEstado(rs.getBoolean("estadoProducto"));
                pro.setCategoria(cat);

                Inventario inv = new Inventario();
                inv.setIdInventario(rs.getInt("idInventario"));
                inv.setStockActual(rs.getInt("stockActual"));
                inv.setStockMinimo(rs.getInt("stockMinimo"));
                inv.setUbicacion(rs.getString("ubicacion"));
                inv.setFechaActualizacion(rs.getDate("fechaActualizacion"));
                inv.setEstado(rs.getString("estado"));

                inv.getProductos().add(pro);

                lista.add(inv);
            }
            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);
        } catch (SQLException e) {
            System.out.println("Error listar inventario: " + e.getMessage());
        }

        return lista;
    }

    public boolean existeProductoEnInventario(int idProducto) {

        String sql = "SELECT COUNT(*) FROM Inventario WHERE idProducto = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean existe = rs.getInt(1) > 0;
                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);
                return existe;
            }
            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error verificar inventario: " + e.getMessage());
        }
        return false;
    }
    
    public Inventario buscarPorProducto(int idProducto) {

        String sql = """
            SELECT
                i.idInventario,
                i.stockActual,
                i.stockMinimo,
                i.ubicacion,
                i.fechaActualizacion,
                i.estado,

                p.idProducto,
                p.codigo,
                p.nombre,
                p.marca,
                p.precioCompra,
                p.precioVenta,
                p.stock,
                p.stockMinimo AS stockMinimoProducto,
                p.estado AS estadoProducto,

                c.idCategoria,
                c.nombre AS nombreCategoria,
                c.descripcion,
                c.estado AS estadoCategoria
            FROM Inventario i
            INNER JOIN Producto p ON i.idProducto = p.idProducto
            INNER JOIN Categoria c ON p.idCategoria = c.idCategoria
            WHERE i.idProducto = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idProducto);
        
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Categoria cat = new Categoria();
                cat.setIdCategoria(rs.getInt("idCategoria"));
                cat.setNombre(rs.getString("nombreCategoria"));
                cat.setDescripcion(rs.getString("descripcion"));
                cat.setEstado(rs.getBoolean("estadoCategoria"));

                Producto pro = new Producto();
                pro.setIdProducto(rs.getInt("idProducto"));
                pro.setCodigo(rs.getString("codigo"));
                pro.setNombre(rs.getString("nombre"));
                pro.setMarca(rs.getString("marca"));
                pro.setPrecioCompra(rs.getDouble("precioCompra"));
                pro.setPrecioVenta(rs.getDouble("precioVenta"));
                pro.setStock(rs.getInt("stock"));
                pro.setStockMinimo(rs.getInt("stockMinimoProducto"));
                pro.setEstado(rs.getBoolean("estadoProducto"));
                pro.setCategoria(cat);

                Inventario inv = new Inventario();
                inv.setIdInventario(rs.getInt("idInventario"));
                inv.setStockActual(rs.getInt("stockActual"));
                inv.setStockMinimo(rs.getInt("stockMinimo"));
                inv.setUbicacion(rs.getString("ubicacion"));
                inv.setFechaActualizacion(rs.getDate("fechaActualizacion"));
                inv.setEstado(rs.getString("estado"));

                inv.getProductos().add(pro);

                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);
                return inv;
            }
            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);
        } catch (SQLException e) {
            System.out.println("Error buscar inventario por producto: " + e.getMessage());
        }

        return null;
    }
    
    //actualizar fecha
    public boolean actualizarFecha(int idInventario) {
        String sql = """
            UPDATE Inventario
            SET fechaActualizacion=?
            WHERE idInventario=?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setTimestamp(1,new Timestamp(System.currentTimeMillis()));
            ps.setInt(2,idInventario);

            ps.executeUpdate();

            ConexionBD.cerrar(cn);

            return true;

        } catch(SQLException e){

            System.out.println(e.getMessage());

            return false;
        }
    }
}

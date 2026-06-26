/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Categoria;
import modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class ProductoDAO {
    public boolean registrar(Producto pro) {

        String sql = """
            INSERT INTO Producto
            (idCategoria, codigo, nombre, marca, precioCompra, precioVenta,
             stock, stockMinimo, estado)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, pro.getCategoria().getIdCategoria());
            ps.setString(2, pro.getCodigo());
            ps.setString(3, pro.getNombre());
            ps.setString(4, pro.getMarca());
            ps.setDouble(5, pro.getPrecioCompra());
            ps.setDouble(6, pro.getPrecioVenta());
            ps.setInt(7, pro.getStock());
            ps.setInt(8, pro.getStockMinimo());
            ps.setBoolean(9, pro.isEstado());

            ps.executeUpdate();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error registrar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Producto pro) {
        String sql = """
            UPDATE Producto SET
                idCategoria = ?,
                codigo = ?,
                nombre = ?,
                marca = ?,
                precioCompra = ?,
                precioVenta = ?,
                stock = ?,
                stockMinimo = ?,
                estado = ?
            WHERE idProducto = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, pro.getCategoria().getIdCategoria());
            ps.setString(2, pro.getCodigo());
            ps.setString(3, pro.getNombre());
            ps.setString(4, pro.getMarca());
            ps.setDouble(5, pro.getPrecioCompra());
            ps.setDouble(6, pro.getPrecioVenta());
            ps.setInt(7, pro.getStock());
            ps.setInt(8, pro.getStockMinimo());
            ps.setBoolean(9, pro.isEstado());
            ps.setInt(10, pro.getIdProducto());

            ps.executeUpdate();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idProducto) {

        String sql = "DELETE FROM Producto WHERE idProducto = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idProducto);
            ps.executeUpdate();

            ConexionBD.cerrar(cn);
            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminar producto: " + e.getMessage());
            return false;
        }
    }

    public Producto buscarPorCodigo(String codigo) {

        String sql = """
            SELECT 
                p.idProducto,
                p.codigo,
                p.nombre,
                p.marca,
                p.precioCompra,
                p.precioVenta,
                p.stock,
                p.stockMinimo,
                p.estado,
                c.idCategoria,
                c.nombre AS nombreCategoria,
                c.descripcion,
                c.estado AS estadoCategoria
            FROM Producto p
            INNER JOIN Categoria c ON p.idCategoria = c.idCategoria
            WHERE p.codigo = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, codigo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Producto pro = new Producto();
                Categoria cat = new Categoria();

                cat.setIdCategoria(rs.getInt("idCategoria"));
                cat.setNombre(rs.getString("nombreCategoria"));
                cat.setDescripcion(rs.getString("descripcion"));
                cat.setEstado(rs.getBoolean("estadoCategoria"));

                pro.setIdProducto(rs.getInt("idProducto"));
                pro.setCodigo(rs.getString("codigo"));
                pro.setNombre(rs.getString("nombre"));
                pro.setMarca(rs.getString("marca"));
                pro.setPrecioCompra(rs.getDouble("precioCompra"));
                pro.setPrecioVenta(rs.getDouble("precioVenta"));
                pro.setStock(rs.getInt("stock"));
                pro.setStockMinimo(rs.getInt("stockMinimo"));
                pro.setEstado(rs.getBoolean("estado"));
                pro.setCategoria(cat);

                ConexionBD.cerrar(cn);
                return pro;
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error buscar producto: " + e.getMessage());
        }

        return null;
    }

    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();

        String sql = """
            SELECT 
                p.idProducto,
                p.codigo,
                p.nombre,
                p.marca,
                p.precioCompra,
                p.precioVenta,
                p.stock,
                p.stockMinimo,
                p.estado,
                c.idCategoria,
                c.nombre AS nombreCategoria,
                c.descripcion,
                c.estado AS estadoCategoria
            FROM Producto p
            INNER JOIN Categoria c ON p.idCategoria = c.idCategoria
            ORDER BY p.idProducto DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Producto pro = new Producto();
                Categoria cat = new Categoria();

                cat.setIdCategoria(rs.getInt("idCategoria"));
                cat.setNombre(rs.getString("nombreCategoria"));
                cat.setDescripcion(rs.getString("descripcion"));
                cat.setEstado(rs.getBoolean("estadoCategoria"));

                pro.setIdProducto(rs.getInt("idProducto"));
                pro.setCodigo(rs.getString("codigo"));
                pro.setNombre(rs.getString("nombre"));
                pro.setMarca(rs.getString("marca"));
                pro.setPrecioCompra(rs.getDouble("precioCompra"));
                pro.setPrecioVenta(rs.getDouble("precioVenta"));
                pro.setStock(rs.getInt("stock"));
                pro.setStockMinimo(rs.getInt("stockMinimo"));
                pro.setEstado(rs.getBoolean("estado"));
                pro.setCategoria(cat);

                lista.add(pro);
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error listar productos: " + e.getMessage());
        }

        return lista;
    }

    public boolean existeCodigo(String codigo) {

        String sql = "SELECT COUNT(*) FROM Producto WHERE codigo = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, codigo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean existe = rs.getInt(1) > 0;
                ConexionBD.cerrar(cn);
                return existe;
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error verificar código producto: " + e.getMessage());
        }
        return false;
    }
}

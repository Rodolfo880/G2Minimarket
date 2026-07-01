/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class CategoriaDAO {
    public boolean registrar(Categoria cat) {

        String sql = """
            INSERT INTO Categoria
            (nombre, descripcion, estado)
            VALUES (?, ?, ?)
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, cat.getNombre());
            ps.setString(2, cat.getDescripcion());
            ps.setBoolean(3, cat.isEstado());

            ps.executeUpdate();

            ps.close();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error registrar categoría: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Categoria cat) {

        String sql = """
            UPDATE Categoria SET
                nombre = ?,
                descripcion = ?,
                estado = ?
            WHERE idCategoria = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, cat.getNombre());
            ps.setString(2, cat.getDescripcion());
            ps.setBoolean(3, cat.isEstado());
            ps.setInt(4, cat.getIdCategoria());

            ps.executeUpdate();

            ps.close();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizar categoría: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idCategoria) {

        if (tieneProductosAsociados(idCategoria)) {
            return desactivar(idCategoria);
        }

        String sql = "DELETE FROM Categoria WHERE idCategoria = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idCategoria);
            ps.executeUpdate();

            ps.close();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminar categoría: " + e.getMessage());
            return false;
        }
    }

    public boolean desactivar(int idCategoria) {

        String sql = "UPDATE Categoria SET estado = 0 WHERE idCategoria = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idCategoria);
            ps.executeUpdate();

            ps.close();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error desactivar categoría: " + e.getMessage());
            return false;
        }
    }

    public boolean tieneProductosAsociados(int idCategoria) {

        String sql = "SELECT COUNT(*) FROM Producto WHERE idCategoria = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idCategoria);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean tieneProductos = rs.getInt(1) > 0;

                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);

                return tieneProductos;
            }

            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error verificar productos asociados a categoría: " + e.getMessage());
        }

        return false;
    }

    public Categoria buscarPorId(int idCategoria) {

        String sql = "SELECT * FROM Categoria WHERE idCategoria = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idCategoria);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Categoria cat = new Categoria();

                cat.setIdCategoria(rs.getInt("idCategoria"));
                cat.setNombre(rs.getString("nombre"));
                cat.setDescripcion(rs.getString("descripcion"));
                cat.setEstado(rs.getBoolean("estado"));

                rs.close();
                ps.close();
                ConexionBD.cerrar(cn);

                return cat;
            }

            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error buscar categoría: " + e.getMessage());
        }

        return null;
    }

    public List<Categoria> listar() {

        List<Categoria> lista = new ArrayList<>();

        String sql = "SELECT * FROM Categoria ORDER BY idCategoria DESC";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Categoria cat = new Categoria();

                cat.setIdCategoria(rs.getInt("idCategoria"));
                cat.setNombre(rs.getString("nombre"));
                cat.setDescripcion(rs.getString("descripcion"));
                cat.setEstado(rs.getBoolean("estado"));

                lista.add(cat);
            }

            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error listar categorías: " + e.getMessage());
        }

        return lista;
    }

    public List<Categoria> listarActivas() {

        List<Categoria> lista = new ArrayList<>();

        String sql = "SELECT * FROM Categoria WHERE estado = 1 ORDER BY nombre ASC";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Categoria cat = new Categoria();

                cat.setIdCategoria(rs.getInt("idCategoria"));
                cat.setNombre(rs.getString("nombre"));
                cat.setDescripcion(rs.getString("descripcion"));
                cat.setEstado(rs.getBoolean("estado"));

                lista.add(cat);
            }

            rs.close();
            ps.close();
            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error listar categorías activas: " + e.getMessage());
        }

        return lista;
    }

    public boolean existeNombre(String nombre) {

        String sql = "SELECT COUNT(*) FROM Categoria WHERE UPPER(nombre) = UPPER(?)";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nombre.trim());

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
            System.out.println("Error verificar nombre de categoría: " + e.getMessage());
        }
        return false;
    }
}

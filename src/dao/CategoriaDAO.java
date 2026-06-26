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
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizar categoría: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idCategoria) {

        String sql = "DELETE FROM Categoria WHERE idCategoria = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idCategoria);
            ps.executeUpdate();

            ConexionBD.cerrar(cn);
            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminar categoría: " + e.getMessage());
            return false;
        }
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

                ConexionBD.cerrar(cn);
                return cat;
            }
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

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error listar categorías: " + e.getMessage());
        }

        return lista;
    }

    public boolean existeNombre(String nombre) {

        String sql = "SELECT COUNT(*) FROM Categoria WHERE nombre = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                boolean existe = rs.getInt(1) > 0;
                ConexionBD.cerrar(cn);
                return existe;
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error verificar categoría: " + e.getMessage());
        }

        return false;
    }
}

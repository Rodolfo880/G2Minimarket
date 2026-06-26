/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.CategoriaDAO;
import modelo.Categoria;
import java.util.List;
/**
 *
 * @author USUARIO
 */
public class ControladorCategoria {
    private CategoriaDAO categoriaDAO;

    public ControladorCategoria() {
        categoriaDAO = new CategoriaDAO();
    }

    public boolean registrarCategoria(Categoria cat) {

        if (categoriaDAO.existeNombre(cat.getNombre())) {
            System.out.println("La categoria ya esta registrada");
            return false;
        }

        return categoriaDAO.registrar(cat);
    }

    public boolean actualizarCategoria(Categoria cat) {
        return categoriaDAO.actualizar(cat);
    }

    public boolean eliminarCategoria(int idCategoria) {
        return categoriaDAO.eliminar(idCategoria);
    }

    public Categoria buscarPorId(int idCategoria) {
        return categoriaDAO.buscarPorId(idCategoria);
    }

    public List<Categoria> listarCategorias() {
        return categoriaDAO.listar();
    }

    public boolean existeNombre(String nombre) {
        return categoriaDAO.existeNombre(nombre);
    }
}

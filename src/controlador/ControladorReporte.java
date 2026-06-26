/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ReporteDAO;
import java.util.List;
import modelo.Reporte;

/**
 *
 * @author USUARIO
 */
public class ControladorReporte {
    private ReporteDAO reporteDAO;

    public ControladorReporte() {
        reporteDAO = new ReporteDAO();
    }

    public boolean registrarReporte(Reporte reporte) {
        return reporteDAO.registrar(reporte);
    }

    public boolean actualizarReporte(Reporte reporte) {
        return reporteDAO.actualizar(reporte);
    }

    public boolean eliminarReporte(int idReporte) {
        return reporteDAO.eliminar(idReporte);
    }

    public Reporte buscarReporte(int idReporte) {
        return reporteDAO.buscarPorId(idReporte);
    }

    public List<Reporte> listarReportes() {
        return reporteDAO.listar();
    }
}

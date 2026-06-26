/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.AsistenciaDAO;
import java.util.List;
import modelo.Asistencia;

/**
 *
 * @author USUARIO
 */
public class ControladorAsistencia {
    private AsistenciaDAO asistenciaDAO;

    public ControladorAsistencia() {
        asistenciaDAO = new AsistenciaDAO();
    }

    public boolean registrarAsistencia(Asistencia asistencia) {
        return asistenciaDAO.registrar(asistencia);
    }

    public boolean actualizarAsistencia(Asistencia asistencia) {
        return asistenciaDAO.actualizar(asistencia);
    }

    public boolean eliminarAsistencia(int idAsistencia) {
        return asistenciaDAO.eliminar(idAsistencia);
    }

    public Asistencia buscarAsistencia(int idAsistencia) {
        return asistenciaDAO.buscarPorId(idAsistencia);
    }

    public List<Asistencia> listarAsistencias() {
        return asistenciaDAO.listar();
    }
}

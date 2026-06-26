/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Asistencia;
import modelo.Empleado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class AsistenciaDAO {
    public boolean registrar(Asistencia asistencia) {

        String sql = """
            INSERT INTO Asistencia
            (idEmpleado, fecha, horaEntrada, horaSalida, estado, observacion)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            int idEmpleado = obtenerIdEmpleado(cn, asistencia.getEmpleado().getIdPersona());

            ps.setInt(1, idEmpleado);
            ps.setDate(2, new java.sql.Date(asistencia.getFecha().getTime()));
            ps.setTime(3, Time.valueOf(asistencia.getHoraEntrada()));
            ps.setTime(4, Time.valueOf(asistencia.getHoraSalida()));
            ps.setString(5, asistencia.getEstado());
            ps.setString(6, asistencia.getObservacion());

            ps.executeUpdate();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error registrar asistencia: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Asistencia asistencia) {

        String sql = """
            UPDATE Asistencia SET
                idEmpleado = ?,
                fecha = ?,
                horaEntrada = ?,
                horaSalida = ?,
                estado = ?,
                observacion = ?
            WHERE idAsistencia = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            int idEmpleado = obtenerIdEmpleado(cn, asistencia.getEmpleado().getIdPersona());

            ps.setInt(1, idEmpleado);
            ps.setDate(2, new java.sql.Date(asistencia.getFecha().getTime()));
            ps.setTime(3, Time.valueOf(asistencia.getHoraEntrada()));
            ps.setTime(4, Time.valueOf(asistencia.getHoraSalida()));
            ps.setString(5, asistencia.getEstado());
            ps.setString(6, asistencia.getObservacion());
            ps.setInt(7, asistencia.getIdAsistencia());

            ps.executeUpdate();
            ConexionBD.cerrar(cn);

            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizar asistencia: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idAsistencia) {

        String sql = "DELETE FROM Asistencia WHERE idAsistencia = ?";

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idAsistencia);
            ps.executeUpdate();

            ConexionBD.cerrar(cn);
            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminar asistencia: " + e.getMessage());
            return false;
        }
    }

    public Asistencia buscarPorId(int idAsistencia) {

        String sql = """
            SELECT
                a.idAsistencia,
                a.fecha,
                a.horaEntrada,
                a.horaSalida,
                a.estado,
                a.observacion,

                p.idPersona,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                e.codigoEmpleado
            FROM Asistencia a
            INNER JOIN Empleado e ON a.idEmpleado = e.idEmpleado
            INNER JOIN Persona p ON e.idPersona = p.idPersona
            WHERE a.idAsistencia = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, idAsistencia);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Empleado empleado = new Empleado();
                empleado.setIdPersona(rs.getInt("idPersona"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setApPaterno(rs.getString("apPaterno"));
                empleado.setApMaterno(rs.getString("apMaterno"));
                empleado.setCodigoEmpleado(rs.getString("codigoEmpleado"));

                Asistencia asistencia = new Asistencia();
                asistencia.setIdAsistencia(rs.getInt("idAsistencia"));
                asistencia.setFecha(rs.getDate("fecha"));
                asistencia.setHoraEntrada(rs.getTime("horaEntrada").toString());
                asistencia.setHoraSalida(rs.getTime("horaSalida").toString());
                asistencia.setEstado(rs.getString("estado"));
                asistencia.setObservacion(rs.getString("observacion"));
                asistencia.setEmpleado(empleado);

                ConexionBD.cerrar(cn);
                return asistencia;
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error buscar asistencia: " + e.getMessage());
        }

        return null;
    }

    public List<Asistencia> listar() {

        List<Asistencia> lista = new ArrayList<>();

        String sql = """
            SELECT
                a.idAsistencia,
                a.fecha,
                a.horaEntrada,
                a.horaSalida,
                a.estado,
                a.observacion,

                p.idPersona,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                e.codigoEmpleado
            FROM Asistencia a
            INNER JOIN Empleado e ON a.idEmpleado = e.idEmpleado
            INNER JOIN Persona p ON e.idPersona = p.idPersona
            ORDER BY a.idAsistencia DESC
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

                Asistencia asistencia = new Asistencia();
                asistencia.setIdAsistencia(rs.getInt("idAsistencia"));
                asistencia.setFecha(rs.getDate("fecha"));
                asistencia.setHoraEntrada(rs.getTime("horaEntrada").toString());
                asistencia.setHoraSalida(rs.getTime("horaSalida").toString());
                asistencia.setEstado(rs.getString("estado"));
                asistencia.setObservacion(rs.getString("observacion"));
                asistencia.setEmpleado(empleado);

                lista.add(asistencia);
            }

            ConexionBD.cerrar(cn);

        } catch (SQLException e) {
            System.out.println("Error listar asistencias: " + e.getMessage());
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

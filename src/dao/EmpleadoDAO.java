/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Empleado;
/**
 *
 * @author USUARIO
 */
public class EmpleadoDAO {
    public boolean registrar(Empleado emp) {
        String sqlPersona = """
            INSERT INTO Persona
            (tipoDocumento, nroDocumento, nombre, apPaterno, apMaterno,
             fechaNacimiento, sexo, telefono, correo, direccion, estado)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        String sqlEmpleado = """
            INSERT INTO Empleado
            (idPersona, codigoEmpleado, fechaIngreso, cargo, sueldo, idJefe)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psPersona = cn.prepareStatement(
                    sqlPersona,
                    Statement.RETURN_GENERATED_KEYS
            );

            psPersona.setString(1, emp.getTipoDocumento());
            psPersona.setString(2, emp.getNroDocumento());
            psPersona.setString(3, emp.getNombre());
            psPersona.setString(4, emp.getApPaterno());
            psPersona.setString(5, emp.getApMaterno());

            if (emp.getFechaNacimiento() != null) {
                psPersona.setDate(6, new java.sql.Date(emp.getFechaNacimiento().getTime()));
            } else {
                psPersona.setNull(6, Types.DATE);
            }

            psPersona.setString(7, emp.getSexo());
            psPersona.setString(8, emp.getTelefono());
            psPersona.setString(9, emp.getCorreo());
            psPersona.setString(10, emp.getDireccion());
            psPersona.setBoolean(11, emp.isEstado());

            psPersona.executeUpdate();

            ResultSet rs = psPersona.getGeneratedKeys();

            int idPersona = 0;

            if (rs.next()) {
                idPersona = rs.getInt(1);
            }

            PreparedStatement psEmpleado = cn.prepareStatement(sqlEmpleado);

            psEmpleado.setInt(1, idPersona);
            psEmpleado.setString(2, emp.getCodigoEmpleado());

            if (emp.getFechaIngreso() != null) {
                psEmpleado.setDate(3, new java.sql.Date(emp.getFechaIngreso().getTime()));
            } else {
                psEmpleado.setNull(3, Types.DATE);
            }

            psEmpleado.setString(4, emp.getCargo());
            psEmpleado.setDouble(5, emp.getSueldo());

            if (emp.getJefe() != null) {
                psEmpleado.setInt(6, emp.getJefe().getIdPersona());
            } else {
                psEmpleado.setNull(6, Types.INTEGER);
            }

            psEmpleado.executeUpdate();

            cn.commit();
            return true;

        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback: " + ex.getMessage());
            }

            System.out.println("Error registrar empleado: " + e.getMessage());
            return false;

        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public boolean actualizar(Empleado emp) {

        String sqlPersona = """
            UPDATE Persona SET
                tipoDocumento = ?,
                nroDocumento = ?,
                nombre = ?,
                apPaterno = ?,
                apMaterno = ?,
                fechaNacimiento = ?,
                sexo = ?,
                telefono = ?,
                correo = ?,
                direccion = ?,
                estado = ?
            WHERE idPersona = ?
        """;

        String sqlEmpleado = """
            UPDATE Empleado SET
                codigoEmpleado = ?,
                fechaIngreso = ?,
                cargo = ?,
                sueldo = ?,
                idJefe = ?
            WHERE idPersona = ?
        """;

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psPersona = cn.prepareStatement(sqlPersona);

            psPersona.setString(1, emp.getTipoDocumento());
            psPersona.setString(2, emp.getNroDocumento());
            psPersona.setString(3, emp.getNombre());
            psPersona.setString(4, emp.getApPaterno());
            psPersona.setString(5, emp.getApMaterno());

            if (emp.getFechaNacimiento() != null) {
                psPersona.setDate(6, new java.sql.Date(emp.getFechaNacimiento().getTime()));
            } else {
                psPersona.setNull(6, Types.DATE);
            }

            psPersona.setString(7, emp.getSexo());
            psPersona.setString(8, emp.getTelefono());
            psPersona.setString(9, emp.getCorreo());
            psPersona.setString(10, emp.getDireccion());
            psPersona.setBoolean(11, emp.isEstado());
            psPersona.setInt(12, emp.getIdPersona());

            psPersona.executeUpdate();

            PreparedStatement psEmpleado = cn.prepareStatement(sqlEmpleado);

            psEmpleado.setString(1, emp.getCodigoEmpleado());

            if (emp.getFechaIngreso() != null) {
                psEmpleado.setDate(2, new java.sql.Date(emp.getFechaIngreso().getTime()));
            } else {
                psEmpleado.setNull(2, Types.DATE);
            }

            psEmpleado.setString(3, emp.getCargo());
            psEmpleado.setDouble(4, emp.getSueldo());

            if (emp.getJefe() != null) {
                psEmpleado.setInt(5, emp.getJefe().getIdPersona());
            } else {
                psEmpleado.setNull(5, Types.INTEGER);
            }

            psEmpleado.setInt(6, emp.getIdPersona());

            psEmpleado.executeUpdate();

            cn.commit();
            return true;

        } catch (SQLException e) {
            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback: " + ex.getMessage());
            }
            System.out.println("Error actualizar empleado: " + e.getMessage());
            return false;
        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public boolean eliminar(int idPersona) {
        String sqlEmpleado = "DELETE FROM Empleado WHERE idPersona = ?";
        String sqlPersona = "DELETE FROM Persona WHERE idPersona = ?";

        Connection cn = null;

        try {
            cn = ConexionBD.conectar();
            cn.setAutoCommit(false);

            PreparedStatement psEmpleado = cn.prepareStatement(sqlEmpleado);
            psEmpleado.setInt(1, idPersona);
            psEmpleado.executeUpdate();

            PreparedStatement psPersona = cn.prepareStatement(sqlPersona);
            psPersona.setInt(1, idPersona);
            psPersona.executeUpdate();

            cn.commit();
            return true;
        } catch (SQLException e) {

            try {
                if (cn != null) {
                    cn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Error rollback: " + ex.getMessage());
            }
            System.out.println("Error eliminar empleado: " + e.getMessage());
            return false;
        } finally {
            ConexionBD.cerrar(cn);
        }
    }

    public Empleado buscarPorDocumento(String nroDocumento) {
        String sql = """
            SELECT 
                p.idPersona,
                p.tipoDocumento,
                p.nroDocumento,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                p.fechaNacimiento,
                p.sexo,
                p.telefono,
                p.correo,
                p.direccion,
                p.estado,
                e.codigoEmpleado,
                e.fechaIngreso,
                e.cargo,
                e.sueldo
            FROM Persona p
            INNER JOIN Empleado e ON p.idPersona = e.idPersona
            WHERE p.nroDocumento = ?
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, nroDocumento);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Empleado emp = new Empleado();

                emp.setIdPersona(rs.getInt("idPersona"));
                emp.setTipoDocumento(rs.getString("tipoDocumento"));
                emp.setNroDocumento(rs.getString("nroDocumento"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApPaterno(rs.getString("apPaterno"));
                emp.setApMaterno(rs.getString("apMaterno"));
                emp.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                emp.setSexo(rs.getString("sexo"));
                emp.setTelefono(rs.getString("telefono"));
                emp.setCorreo(rs.getString("correo"));
                emp.setDireccion(rs.getString("direccion"));
                emp.setEstado(rs.getBoolean("estado"));
                emp.setCodigoEmpleado(rs.getString("codigoEmpleado"));
                emp.setFechaIngreso(rs.getDate("fechaIngreso"));
                emp.setCargo(rs.getString("cargo"));
                emp.setSueldo(rs.getDouble("sueldo"));

                return emp;
            }

        } catch (SQLException e) {
            System.out.println("Error buscar empleado: " + e.getMessage());
        }

        return null;
    }

    public List<Empleado> listar() {

        List<Empleado> lista = new ArrayList<>();

        String sql = """
            SELECT 
                p.idPersona,
                p.tipoDocumento,
                p.nroDocumento,
                p.nombre,
                p.apPaterno,
                p.apMaterno,
                p.fechaNacimiento,
                p.sexo,
                p.telefono,
                p.correo,
                p.direccion,
                p.estado,
                e.codigoEmpleado,
                e.fechaIngreso,
                e.cargo,
                e.sueldo
            FROM Persona p
            INNER JOIN Empleado e ON p.idPersona = e.idPersona
            ORDER BY p.idPersona DESC
        """;

        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Empleado emp = new Empleado();
                emp.setIdPersona(rs.getInt("idPersona"));
                emp.setTipoDocumento(rs.getString("tipoDocumento"));
                emp.setNroDocumento(rs.getString("nroDocumento"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApPaterno(rs.getString("apPaterno"));
                emp.setApMaterno(rs.getString("apMaterno"));
                emp.setFechaNacimiento(rs.getDate("fechaNacimiento"));
                emp.setSexo(rs.getString("sexo"));
                emp.setTelefono(rs.getString("telefono"));
                emp.setCorreo(rs.getString("correo"));
                emp.setDireccion(rs.getString("direccion"));
                emp.setEstado(rs.getBoolean("estado"));
                emp.setCodigoEmpleado(rs.getString("codigoEmpleado"));
                emp.setFechaIngreso(rs.getDate("fechaIngreso"));
                emp.setCargo(rs.getString("cargo"));
                emp.setSueldo(rs.getDouble("sueldo"));
                lista.add(emp);
            }
        } catch (SQLException e) {
            System.out.println("Error listar empleados: " + e.getMessage());
        }
        return lista;
    }

    public boolean existeDocumento(String nroDocumento) {
        String sql = "SELECT COUNT(*) FROM Persona WHERE nroDocumento = ?";
        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, nroDocumento);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error verificar documento: " + e.getMessage());
        }
        return false;    }

    public boolean existeCodigo(String codigoEmpleado) {
        String sql = "SELECT COUNT(*) FROM Empleado WHERE codigoEmpleado = ?";
        try {
            Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigoEmpleado);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error verificar código empleado: " + e.getMessage());
        }
        return false;
    }
}

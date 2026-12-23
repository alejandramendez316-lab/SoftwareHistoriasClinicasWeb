
package historiasclinicas.dao;

import historiasclinicas.conexion.ConexionBD;
import historiasclinicas.modelo.Paciente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    // CREATE: Registrar paciente
    public boolean registrar(Paciente p) throws SQLException {

        String sql = "INSERT INTO pacientes "
                + "(tipo_documento, numero_documento, nombres, "
                + "apellidos, fecha_nacimiento, sexo, telefono, "
                + "correo, direccion) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            asignarDatos(ps, p);

            return ps.executeUpdate() > 0;
        }
    }

    // READ: Consultar todos los pacientes
    public List<Paciente> listar() throws SQLException {

        List<Paciente> pacientes = new ArrayList<>();

        String sql = "SELECT * FROM pacientes ORDER BY id_paciente";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                pacientes.add(convertirPaciente(rs));
            }
        }

        return pacientes;
    }

    // READ: Buscar paciente por ID
    public Paciente buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM pacientes WHERE id_paciente = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirPaciente(rs);
                }
            }
        }

        return null;
    }

    // UPDATE: Actualizar paciente
    public boolean actualizar(Paciente p) throws SQLException {

        String sql = "UPDATE pacientes SET "
                + "tipo_documento = ?, numero_documento = ?, "
                + "nombres = ?, apellidos = ?, fecha_nacimiento = ?, "
                + "sexo = ?, telefono = ?, correo = ?, direccion = ? "
                + "WHERE id_paciente = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            asignarDatos(ps, p);
            ps.setInt(10, p.getIdPaciente());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE: Eliminar paciente
    public boolean eliminar(int id) throws SQLException {

        String sql = "DELETE FROM pacientes WHERE id_paciente = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    // Asignar los datos del paciente
    private void asignarDatos(PreparedStatement ps, Paciente p)
            throws SQLException {

        ps.setString(1, p.getTipoDocumento());
        ps.setString(2, p.getNumeroDocumento());
        ps.setString(3, p.getNombres());
        ps.setString(4, p.getApellidos());

        if (p.getFechaNacimiento() != null) {
            ps.setDate(5, Date.valueOf(p.getFechaNacimiento()));
        } else {
            ps.setNull(5, Types.DATE);
        }

        ps.setString(6, p.getSexo());
        ps.setString(7, p.getTelefono());
        ps.setString(8, p.getCorreo());
        ps.setString(9, p.getDireccion());
    }

    // Convertir un registro de la base de datos en un objeto
    private Paciente convertirPaciente(ResultSet rs)
            throws SQLException {

        Paciente p = new Paciente();

        p.setIdPaciente(rs.getInt("id_paciente"));
        p.setTipoDocumento(rs.getString("tipo_documento"));
        p.setNumeroDocumento(rs.getString("numero_documento"));
        p.setNombres(rs.getString("nombres"));
        p.setApellidos(rs.getString("apellidos"));

        Date fecha = rs.getDate("fecha_nacimiento");

        if (fecha != null) {
            p.setFechaNacimiento(fecha.toLocalDate());
        }

        p.setSexo(rs.getString("sexo"));
        p.setTelefono(rs.getString("telefono"));
        p.setCorreo(rs.getString("correo"));
        p.setDireccion(rs.getString("direccion"));

        return p;
    }
}

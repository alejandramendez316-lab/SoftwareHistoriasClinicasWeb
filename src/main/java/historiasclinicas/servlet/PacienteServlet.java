
package historiasclinicas.servlet;

import historiasclinicas.dao.PacienteDAO;
import historiasclinicas.modelo.Paciente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

@WebServlet("/pacientes")
public class PacienteServlet extends HttpServlet {

    private final PacienteDAO dao = new PacienteDAO();

    // Metodo GET: consultar pacientes y mostrar formularios
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        try {
            switch (accion) {

                case "nuevo":
                    request.setAttribute("paciente", new Paciente());
                    request.getRequestDispatcher(
                            "/WEB-INF/formulario.jsp")
                            .forward(request, response);
                    break;

                case "editar":
                    int id = Integer.parseInt(
                            request.getParameter("id"));

                    Paciente paciente = dao.buscarPorId(id);

                    if (paciente == null) {
                        response.sendError(404);
                        return;
                    }

                    request.setAttribute("paciente", paciente);

                    request.getRequestDispatcher(
                            "/WEB-INF/formulario.jsp")
                            .forward(request, response);
                    break;

                default:
                    request.setAttribute(
                            "pacientes", dao.listar());

                    request.getRequestDispatcher(
                            "/WEB-INF/pacientes.jsp")
                            .forward(request, response);
                    break;
            }

        } catch (SQLException e) {
            throw new ServletException(
                    "Error al consultar pacientes", e);
        } catch (IllegalArgumentException e) {
            response.sendError(400, "Solicitud no valida");
        }
    }

    // Metodo POST: registrar, actualizar y eliminar
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");

        try {

            if ("eliminar".equals(accion)) {

                int id = Integer.parseInt(
                        request.getParameter("id"));

                dao.eliminar(id);

            } else if ("registrar".equals(accion)
                    || "actualizar".equals(accion)) {

                Paciente p = new Paciente();

                p.setTipoDocumento(
                        request.getParameter("tipoDocumento"));

                p.setNumeroDocumento(
                        request.getParameter("numeroDocumento"));

                p.setNombres(
                        request.getParameter("nombres"));

                p.setApellidos(
                        request.getParameter("apellidos"));

                String fecha = request.getParameter(
                        "fechaNacimiento");

                if (fecha != null && !fecha.isBlank()) {
                    p.setFechaNacimiento(LocalDate.parse(fecha));
                }

                p.setSexo(request.getParameter("sexo"));
                p.setTelefono(request.getParameter("telefono"));
                p.setCorreo(request.getParameter("correo"));
                p.setDireccion(request.getParameter("direccion"));

                if ("actualizar".equals(accion)) {

                    p.setIdPaciente(Integer.parseInt(
                            request.getParameter("id")));

                    dao.actualizar(p);

                } else {
                    dao.registrar(p);
                }

            } else {
                response.sendError(400, "Accion no valida");
                return;
            }

            response.sendRedirect(
                    request.getContextPath() + "/pacientes");

        } catch (SQLException e) {
            throw new ServletException(
                    "Error al gestionar pacientes", e);
        } catch (IllegalArgumentException |
                 java.time.DateTimeException e) {
            response.sendError(400, "Datos no validos");
        }
    }
}

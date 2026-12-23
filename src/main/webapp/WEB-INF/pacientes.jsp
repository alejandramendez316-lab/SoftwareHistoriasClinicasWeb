
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="historiasclinicas.modelo.Paciente" %>

<%!
    private String escapar(Object valor) {
        if (valor == null) return "";
        return valor.toString()
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }
%>

<%
    List<Paciente> pacientes =
        (List<Paciente>) request.getAttribute("pacientes");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de pacientes</title>
    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/estilos.css">
</head>
<body>

<header>
    <h1>Software de Historias Clínicas</h1>
    <p>Módulo de gestión de pacientes</p>
</header>

<main class="contenedor">

    <h2>Listado de pacientes</h2>

    <form action="<%= request.getContextPath() %>/pacientes"
          method="GET">

        <input type="hidden" name="accion" value="nuevo">

        <button type="submit">+ Registrar paciente</button>

    </form>

    <div class="tabla-contenedor">

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Documento</th>
                    <th>Nombres</th>
                    <th>Apellidos</th>
                    <th>Teléfono</th>
                    <th>Correo</th>
                    <th>Acciones</th>
                </tr>
            </thead>

            <tbody>

            <% if (pacientes != null && !pacientes.isEmpty()) {
                for (Paciente p : pacientes) { %>

                <tr>
                    <td><%= p.getIdPaciente() %></td>

                    <td>
                        <%= escapar(p.getTipoDocumento()) %>
                        <%= escapar(p.getNumeroDocumento()) %>
                    </td>

                    <td><%= escapar(p.getNombres()) %></td>
                    <td><%= escapar(p.getApellidos()) %></td>
                    <td><%= escapar(p.getTelefono()) %></td>
                    <td><%= escapar(p.getCorreo()) %></td>

                    <td class="acciones">

                        <a class="boton-editar"
                           href="<%= request.getContextPath() %>/pacientes?accion=editar&id=<%= p.getIdPaciente() %>">
                            Editar
                        </a>

                        <form action="<%= request.getContextPath() %>/pacientes"
                              method="POST"
                              onsubmit="return confirm('¿Desea eliminar este paciente?');">

                            <input type="hidden"
                                   name="accion"
                                   value="eliminar">

                            <input type="hidden"
                                   name="id"
                                   value="<%= p.getIdPaciente() %>">

                            <button type="submit"
                                    class="boton-eliminar">
                                Eliminar
                            </button>

                        </form>

                    </td>
                </tr>

            <% }
               } else { %>

                <tr>
                    <td colspan="7">
                        No hay pacientes registrados.
                    </td>
                </tr>

            <% } %>

            </tbody>
        </table>

    </div>

</main>

</body>
</html>

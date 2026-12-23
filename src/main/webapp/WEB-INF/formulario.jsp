
<%@ page contentType="text/html;charset=UTF-8" %>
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
    Paciente p = (Paciente) request.getAttribute("paciente");
    boolean editar = p.getIdPaciente() > 0;
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de pacientes</title>
    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/estilos.css">
</head>
<body>

<header>
    <h1>Software de Historias Clínicas</h1>
    <p>Módulo de gestión de pacientes</p>
</header>

<main class="contenedor">

    <h2><%= editar ? "Actualizar paciente" : "Registrar paciente" %></h2>

    <form action="<%= request.getContextPath() %>/pacientes"
          method="POST">

        <input type="hidden" name="accion"
               value="<%= editar ? "actualizar" : "registrar" %>">

        <input type="hidden" name="id"
               value="<%= p.getIdPaciente() %>">

        <div class="formulario">

            <div>
                <label>Tipo de documento</label>
                <select name="tipoDocumento" required>
                    <option value="">Seleccione</option>
                    <option value="CC"
                        <%= "CC".equals(p.getTipoDocumento()) ? "selected" : "" %>>
                        Cédula de ciudadanía
                    </option>
                    <option value="TI"
                        <%= "TI".equals(p.getTipoDocumento()) ? "selected" : "" %>>
                        Tarjeta de identidad
                    </option>
                    <option value="CE"
                        <%= "CE".equals(p.getTipoDocumento()) ? "selected" : "" %>>
                        Cédula de extranjería
                    </option>
                </select>
            </div>

            <div>
                <label>Número de documento</label>
                <input type="text" name="numeroDocumento"
                       maxlength="20"
                       value="<%= escapar(p.getNumeroDocumento()) %>"
                       required>
            </div>

            <div>
                <label>Nombres</label>
                <input type="text" name="nombres"
                       maxlength="100"
                       value="<%= escapar(p.getNombres()) %>"
                       required>
            </div>

            <div>
                <label>Apellidos</label>
                <input type="text" name="apellidos"
                       maxlength="100"
                       value="<%= escapar(p.getApellidos()) %>"
                       required>
            </div>

            <div>
                <label>Fecha de nacimiento</label>
                <input type="date" name="fechaNacimiento"
                       value="<%= escapar(p.getFechaNacimiento()) %>"
                       required>
            </div>

            <div>
                <label>Sexo</label>
                <select name="sexo" required>
                    <option value="">Seleccione</option>
                    <option value="Masculino"
                        <%= "Masculino".equals(p.getSexo()) ? "selected" : "" %>>
                        Masculino
                    </option>
                    <option value="Femenino"
                        <%= "Femenino".equals(p.getSexo()) ? "selected" : "" %>>
                        Femenino
                    </option>
                    <option value="Otro"
                        <%= "Otro".equals(p.getSexo()) ? "selected" : "" %>>
                        Otro
                    </option>
                </select>
            </div>

            <div>
                <label>Teléfono</label>
                <input type="tel" name="telefono"
                       maxlength="20"
                       value="<%= escapar(p.getTelefono()) %>">
            </div>

            <div>
                <label>Correo electrónico</label>
                <input type="email" name="correo"
                       maxlength="150"
                       value="<%= escapar(p.getCorreo()) %>">
            </div>

            <div>
                <label>Dirección</label>
                <input type="text" name="direccion"
                       maxlength="200"
                       value="<%= escapar(p.getDireccion()) %>">
            </div>

        </div>

        <button type="submit">
            <%= editar ? "Actualizar paciente" : "Registrar paciente" %>
        </button>

        <a class="boton-secundario"
           href="<%= request.getContextPath() %>/pacientes">
            Cancelar
        </a>

    </form>

</main>

</body>
</html>

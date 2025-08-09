<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.darwinruiz.edujspapp.models.Carrera" %>
<%@ page import="java.util.List" %>
<%@ page import="com.darwinruiz.edujspapp.repositories.CarreraRepositorio" %>
<%
    CarreraRepositorio repo = new CarreraRepositorio();
    List<Carrera> lista = repo.listar();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Carreras</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container mt-4">
    <h1 class="text-primary mb-4">Listado de Carreras</h1>

    <a href="crearCarrera.jsp" class="btn btn-primary mb-3">➕ Nueva Carrera</a>

    <div class="table-responsive shadow-sm rounded">
        <table class="table table-bordered table-hover align-middle bg-white">
            <thead class="table-primary">
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Código</th>
                <th>Facultad</th>
                <th>Nivel</th>
                <th>Modalidades</th>
                <th>Activa</th>
                <th>Descripción</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <%
                if (lista != null && !lista.isEmpty()) {
                    for (Carrera c : lista) {
            %>
            <tr>
                <td><%= c.getId() %></td>
                <td><%= c.getNombre() %></td>
                <td><%= c.getCodigo() %></td>
                <td><%= c.getFacultad() %></td>
                <td><%= c.getNivel() %></td>
                <td><%= String.join(", ", c.getModalidades()) %></td>
                <td><%= c.isEstadoActiva() ? "Sí" : "No" %></td>
                <td><%= c.getDescripcion() %></td>
                <td>
                    <a href="carreras?accion=editar&id=<%= c.getId() %>" class="btn btn-sm btn-outline-primary">✏ Editar</a>
                    <a href="carreras?accion=eliminar&id=<%= c.getId() %>"
                       class="btn btn-sm btn-outline-danger"
                       onclick="return confirm('¿Seguro que quieres eliminar esta carrera?')">🗑 Eliminar</a>
                </td>
            </tr>
            <%
                }
            } else {
            %>
            <tr>
                <td colspan="9" class="text-center text-muted">No hay carreras registradas</td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
</div>

</body>
</html>

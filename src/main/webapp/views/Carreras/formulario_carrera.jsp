<%@ page contentType="text/html" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>${carrera != null ? "Editar carrera" : "Formulario Registro de Carreras"}</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body class="bg-light">

<div class="container mt-4">
  <h2 class="text-primary mb-4">
    ${carrera != null ? "Editar Carrera" : "Formulario Registro de Carreras"}
  </h2>

  <form action="carreras" method="post" class="bg-white p-4 rounded shadow-sm">
    <c:if test="${carrera != null}">
      <input type="hidden" name="id" value="${carrera.id}"/>
    </c:if>

    <div class="mb-3">
      <label class="form-label">Nombre de la Carrera</label>
      <input type="text" name="nombre" class="form-control" required
             value="${carrera != null ? carrera.nombre : ''}"/>
    </div>

    <div class="mb-3">
      <label class="form-label">Código</label>
      <input type="text" name="codigo" class="form-control" required
             value="${carrera != null ? carrera.codigo : ''}"/>
    </div>

    <div class="mb-3">
      <label class="form-label">Facultad</label>
      <input type="text" name="facultad" class="form-control" required
             value="${carrera != null ? carrera.facultad : ''}"/>
    </div>

    <div class="mb-3">
      <label class="form-label">Nivel</label>
      <input type="text" name="nivel" class="form-control" required
             value="${carrera != null ? carrera.nivel : ''}"/>
    </div>

    <div class="mb-3">
      <label class="form-label">Modalidad</label>
      <select name="modalidad" class="form-select" multiple size="4">
        <c:forEach var="modalidad" items="${['Presencial','Virtual','Híbrido','Asincrónico']}">
          <option value="${modalidad}"
                  <c:if test="${carrera != null && carrera.modalidades != null && carrera.modalidades.contains(modalidad)}">selected</c:if>>
              ${modalidad}
          </option>
        </c:forEach>
      </select>
      <div class="form-text">Mantén presionada la tecla Ctrl (Cmd en Mac) para seleccionar varias modalidades.</div>
    </div>

    <div class="form-check mb-3">
      <input type="checkbox" name="estadoactivo" class="form-check-input"
             <c:if test="${carrera != null && carrera.estadoActiva}">checked</c:if>/>
      <label class="form-check-label">Estado Activa</label>
    </div>

    <div class="mb-3">
      <label class="form-label">Descripción</label>
      <textarea name="descripcion" class="form-control" rows="3">${carrera != null ? carrera.descripcion : ''}</textarea>
    </div>

    <div class="d-flex justify-content-between">
      <a href="listarCarreras.jsp" class="btn btn-outline-secondary">⬅ Volver</a>
      <button type="submit" class="btn btn-primary">💾 Guardar</button>
    </div>
  </form>
</div>

</body>
</html>

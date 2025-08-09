package com.darwinruiz.edujspapp.controllers;

import com.darwinruiz.edujspapp.models.Carrera;
import com.darwinruiz.edujspapp.services.CarreraService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet("/carreras")
public class CarreraControlador extends HttpServlet {
    private final CarreraService service = new CarreraService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "listar" -> {
                request.setAttribute("carreras", service.obtenerTodos());
                request.setAttribute("vista", "views/Carreras/lista_carrera.jsp");
            }
            case "nuevo" -> {
                request.setAttribute("carrera", null);
                request.setAttribute("vista", "views/Carreras/formulario_carrera.jsp");
            }
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                Carrera carrera = service.buscarId(id);
                request.setAttribute("carrera", carrera);
                request.setAttribute("vista", "views/Carreras/formulario_carrera.jsp");
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                service.eliminar(id);
                response.sendRedirect("carreras?accion=listar");
                return;
            }
            default -> request.setAttribute("vista", "views/Carreras/formulario_carrera.jsp");
        }
        request.getRequestDispatcher("plantilla.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idc = request.getParameter("id");
        String nombreC = request.getParameter("nombre");
        String codigoc = request.getParameter("codigo");
        String facultadc = request.getParameter("facultad");
        String nivelc = request.getParameter("nivel");
        String[] modalidadc = request.getParameterValues("modalidad");
        boolean estadoactivo = request.getParameter("estadoactivo") != null;
        String descripcionc = request.getParameter("descripcion");

        List<String> modalidadesList = modalidadc != null ? Arrays.asList(modalidadc) : List.of();

        Carrera carrera = new Carrera(
                idc != null && !idc.isBlank() ? Integer.parseInt(idc) : 0,
                nombreC,
                codigoc,
                facultadc,
                nivelc,
                modalidadesList,
                estadoactivo,
                descripcionc
        );

        if (idc == null || idc.isBlank()) {
            service.registrar(carrera);
        } else {
            service.actualizar(carrera);
        }
        response.sendRedirect("carreras?accion=listar");
    }
}

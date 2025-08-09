package com.darwinruiz.edujspapp.repositories;

import com.darwinruiz.edujspapp.models.Profesor;

import java.util.ArrayList;
import java.util.List;

public class ProfesorRepositorio {
    private static final List<Profesor> profesores = new ArrayList<>();
    private static int idProfesor = 1;

    public ProfesorRepositorio() {
        if (profesores.isEmpty()) {
            inicializarDatos();
        }
    }

    private void inicializarDatos() {
        profesores.add(new Profesor(idProfesor++, "Jonathan Sandoval", "jsandoval@gmail.com", "Masculino", true, "Programación", List.of("Programacion 4"), "Hola mundo", "Cocaaa"));
    }

    public List<Profesor> listar() {
        return profesores;
    }

    public void agregar(Profesor profesor) {
        profesor.setId(idProfesor++);
        profesores.add(profesor);  // antes estaba mal escrito
    }

    public Profesor buscarPorId(int id) {
        for (Profesor p : profesores) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void actualizar(Profesor profesor) {
        Profesor existente = buscarPorId(profesor.getId());
        if (existente != null) {
            existente.setNombre(profesor.getNombre());
            existente.setEmail(profesor.getEmail());
            existente.setGenero(profesor.getGenero());
            existente.setEspecialidad(profesor.getEspecialidad());
            existente.setCursosAsignados(profesor.getCursosAsignados());
            existente.setFechaIngreso(profesor.getFechaIngreso());
            existente.setObservaciones(profesor.getObservaciones());
            existente.setTiempoCompleto(profesor.isTiempoCompleto());
        }
    }

    public void eliminar(int id) {
        profesores.removeIf(p -> p.getId() == id);
    }
}

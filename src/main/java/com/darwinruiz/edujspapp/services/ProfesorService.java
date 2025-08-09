package com.darwinruiz.edujspapp.services;

import com.darwinruiz.edujspapp.models.Profesor;
import com.darwinruiz.edujspapp.repositories.ProfesorRepositorio;


import java.util.ArrayList;
import java.util.List;

public class ProfesorService {
    private final ProfesorRepositorio repo = new ProfesorRepositorio();

    public List<Profesor> obtenerTodos() {
        return repo.listar();
    }

    public void registrar(Profesor p) {
        repo.agregar(p);
    }

    public Profesor buscarPorId(int id) {
        return repo.buscarPorId(id);
    }

    public void actualizar(Profesor p) {
        repo.actualizar(p);
    }

    public void eliminar(int id) {
        repo.eliminar(id);
    }
}

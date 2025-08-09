package com.darwinruiz.edujspapp.services;

import com.darwinruiz.edujspapp.models.Carrera;
import com.darwinruiz.edujspapp.repositories.CarreraRepositorio;

import java.util.ArrayList;
import java.util.List;

public class CarreraService {
    public final CarreraRepositorio repositorio = new CarreraRepositorio();

    public List<Carrera> obtenerTodos() {
        return repositorio.listar();
    }
    public void registrar(Carrera c) {
        repositorio.insertar(c);
    }
    public Carrera buscarId(int id) {return repositorio.buscarId(id);}
    public void actualizar(Carrera c) {repositorio.actualizar(c);}
    public void eliminar(int id) {repositorio.eliminar(id);}


}

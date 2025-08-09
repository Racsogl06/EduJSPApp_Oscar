package com.darwinruiz.edujspapp.repositories;

import com.darwinruiz.edujspapp.models.Carrera;

import java.util.ArrayList;
import java.util.List;

public class CarreraRepositorio {

    private static final List<Carrera> carreras = new ArrayList<Carrera>();
    private static int carreraId = 1;

    public CarreraRepositorio() {
        if (carreras.isEmpty()) {
            inicializarDatos();
        }
    }

    private void inicializarDatos() {
        carreras.add(new Carrera(
                carreraId++,
                "Ingeniería en Sistemas",
                "IS101",
                "Facultad de Ingeniería",
                "1",
                List.of("Presencial", "Virtual"),
                true,
                "Formación básica en desarrollo de software, sistemas y tecnologías de la información."
        ));

        carreras.add(new Carrera(
                carreraId++,
                "Administración de Empresas",
                "ADE202",
                "Facultad de Ciencias Económicas",
                "2",
                List.of("Presencial"),
                true,
                "Preparación en gestión, finanzas, marketing y administración de organizaciones."
        ));

        carreras.add(new Carrera(
                carreraId++,
                "Comunicación Social",
                "COM303",
                "Facultad de Ciencias Sociales",
                "3",
                List.of("Presencial", "Híbrido"),
                false,
                "Estudio de medios, comunicación y relaciones públicas."
        ));
    }

    public List<Carrera> listar() {
        return carreras;
    }

    public void insertar(Carrera carrera) {
        carrera.setId(carreraId++);
        carreras.add(carrera);
    }

    public Carrera buscarId(int id) {
        for (Carrera c : carreras) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public void actualizar(Carrera carrera) {
        Carrera existe = buscarId(carrera.getId());
        if (existe != null) {
            existe.setNombre(carrera.getNombre());
            existe.setCodigo(carrera.getCodigo());
            existe.setFacultad(carrera.getFacultad());
            existe.setNivel(carrera.getNivel());
            existe.setModalidades(carrera.getModalidades());
            existe.setEstadoActiva(carrera.isEstadoActiva());
            existe.setDescripcion(carrera.getDescripcion());
        }
    }

    public void eliminar(int id) {
        carreras.removeIf(c -> c.getId() == id);
    }
}

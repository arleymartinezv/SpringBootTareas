package com.Velasquez1.BavmTareas.service;

import com.Velasquez1.BavmTareas.model.EstadoTarea;
import com.Velasquez1.BavmTareas.model.Tarea;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TareaService {

    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(1);

    public Tarea crearTarea(Tarea tarea) {
        tarea.setId(contador.getAndIncrement());
        if (tarea.getEstado() == null) {
            tarea.setEstado(EstadoTarea.PENDIENTE);
        }
        tareas.add(tarea);
        return tarea;
    }

    public List<Tarea> listarTareas() {
        return tareas;
    }

    public Optional<Tarea> obtenerTarea(Long id) {
        return tareas.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public Optional<Tarea> actualizarTarea(Long id, Tarea tareaActualizada) {
        return obtenerTarea(id).map(t -> {
            t.setTitulo(tareaActualizada.getTitulo());
            t.setDescripcion(tareaActualizada.getDescripcion());
            t.setEstado(tareaActualizada.getEstado());
            return t;
        });
    }

    public boolean eliminarTarea(Long id) {
        return tareas.removeIf(t -> t.getId().equals(id));
    }
}

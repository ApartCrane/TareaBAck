package com.example.pro.services;

import com.example.pro.entities.Tarea;
import java.util.List;
import java.util.Optional;

public interface TareaService {

    Tarea saveTarea(Tarea tarea);
    Tarea updateTarea(Tarea tarea);
    List<Tarea> getTareas();
    Optional<Tarea> getTareaById(Long id);
    void deleteTarea(Long id);
}

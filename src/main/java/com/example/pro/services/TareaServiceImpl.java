package com.example.pro.services;

import com.example.pro.entities.Tarea;
import com.example.pro.repositories.TareaRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class TareaServiceImpl implements TareaService {
    @Autowired
    TareaRepositories  tareaRepositories;

    @Override
    public Tarea saveTarea(Tarea tarea) {
        return tareaRepositories.save(tarea);
    }

    @Override
    public Tarea updateTarea(Tarea tarea) {
        return tareaRepositories.save(tarea);
    }
    @Override
    public List<Tarea> getTareas() {
        return tareaRepositories.findAll();
    }
    @Override
    public Optional<Tarea> getTareaById(Long id) {
        return tareaRepositories.findById(id);
    }
    @Override
    public void deleteTarea(Long id) {
        tareaRepositories.deleteById(id);
    }
}

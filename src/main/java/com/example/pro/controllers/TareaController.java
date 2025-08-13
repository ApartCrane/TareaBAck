package com.example.pro.controllers;

import com.example.pro.entities.Tarea;
import com.example.pro.services.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/tarea")
@CrossOrigin("http:localhost:4060/")
public class TareaController {
    @Autowired
    TareaService tareaServiceImpl;

    @PostMapping
    public ResponseEntity<Tarea> saveTarea(@RequestBody Tarea tarea) {
        try {
            Tarea saveTarea = tareaServiceImpl.saveTarea(tarea);
            return new ResponseEntity<>(saveTarea, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping
    public ResponseEntity<Tarea> updateTarea(@RequestBody Tarea tarea) {
        try {
            Tarea saveTarea = tareaServiceImpl.updateTarea(tarea);
            return new ResponseEntity<>(saveTarea, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<Tarea>> findAllTarea() {
        return new ResponseEntity<>(tareaServiceImpl.getTareas(), HttpStatus.OK);
    }
    @GetMapping("/id")
    public ResponseEntity<Tarea> getTareaById(@PathVariable Long id) {
        Optional<Tarea> tarea = tareaServiceImpl.getTareaById(id);
        if(tarea.isEmpty())
            return new ResponseEntity<>(tarea.get(), HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(tarea.get(), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Tarea> deleteTarea(@PathVariable Long id) {
        Optional<Tarea> tarea = tareaServiceImpl.getTareaById(id);
        if(tarea.isEmpty()){
            tareaServiceImpl.deleteTarea(tarea.get().getId());
            return new ResponseEntity<>(tarea.get(), HttpStatus.OK);
        }else{
            return new ResponseEntity<>(tarea.get(), HttpStatus.NOT_FOUND);
        }
    }
}

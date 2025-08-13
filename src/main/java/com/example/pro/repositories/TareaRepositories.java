package com.example.pro.repositories;

import com.example.pro.entities.Tarea;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Book;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
@Repository
public interface TareaRepositories extends JpaRepository<Tarea, Long> {

}
package com.task.starwars.repository;

import com.task.starwars.entity.Jedi;

import java.util.List;
import java.util.Map;

public interface JediRepository<T extends Jedi> {
    List<T> findAll();
    T findById(int id);
    T save(T jedi);
    T replace(int id, T jedi);
    T delete(int id);
}

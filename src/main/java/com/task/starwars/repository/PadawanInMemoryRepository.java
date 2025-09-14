package com.task.starwars.repository;

import com.task.starwars.entity.Jedi;
import com.task.starwars.entity.Padawan;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PadawanInMemoryRepository implements JediRepository<Padawan>{
    private Map<Integer, Padawan> padawans = new HashMap<>();

    @Override
    public List<Padawan> findAll() {
        return new ArrayList<>(padawans.values());
    }

    @Override
    public Padawan findById(int id) {
        return this.padawans.get(id);
    }

    @Override
    public Padawan save(Padawan jedi) {
        this.padawans.put(jedi.getId(), jedi);
        return jedi;
    }

    @Override
    public Padawan replace(int id, Padawan jedi) {
        this.padawans.replace(id, jedi);
        return jedi;
    }

    @Override
    public Padawan delete(int id) {
        return this.padawans.remove(id);
    }
}

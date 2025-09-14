package com.task.starwars.repository;

import com.task.starwars.entity.Jedi;

import java.util.List;

public class MasterInMemoryRepository implements JediRepository {
    @Override
    public List findAll() {
        return List.of();
    }

    @Override
    public Jedi findById(int id) {
        return null;
    }

    @Override
    public Jedi save(Jedi jedi) {
        return null;
    }

    @Override
    public Jedi replace(int id, Jedi jedi) {
        return null;
    }

    @Override
    public Jedi delete(int id) {
        return null;
    }
}

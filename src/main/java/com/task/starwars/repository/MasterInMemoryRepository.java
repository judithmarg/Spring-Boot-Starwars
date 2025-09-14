package com.task.starwars.repository;

import com.task.starwars.entity.Master;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class MasterInMemoryRepository implements JediRepository<Master> {
    private List<Master> masters = new LinkedList<>();
    private static MasterInMemoryRepository instance;

    private MasterInMemoryRepository() {}

    public static MasterInMemoryRepository getInstance() {
        if(MasterInMemoryRepository.instance == null) {
            MasterInMemoryRepository.instance = new MasterInMemoryRepository();
        }
        return MasterInMemoryRepository.instance;
    }

    @Override
    public List<Master> findAll() {
        return new ArrayList<>(this.masters);
    }

    @Override
    public Master findById(int id) {
        ArrayList<Master> mastersList = new ArrayList<>(masters);
        return mastersList
                .stream()
                .filter(master -> master.getId() == id)
                .findAny()
                .orElse(null);
    }

    @Override
    public Master save(Master master) {
        return this.masters.add(master)? master : null;
    }

    @Override
    public Master replace(int id, Master master) {
        Master m = this.findById(id);
        int indexFound = this.masters.indexOf(m);
        this.masters.set(indexFound, master);
        return indexFound > -1 ? master: null;
    }

    @Override
    public Master delete(int id) {
        Master m = this.findById(id);
        int indexFound = this.masters.indexOf(m);
        return this.masters.remove(indexFound);
    }

    @Override
    public void assign(int id, int padawanID) {
        Master m = this.findById(id);
        Set<Integer> learners = m.getPadawans();
        learners.add(padawanID);
        m.setPadawans(learners);
    }

    public Set<Integer> getPadawans(int id) {
        Master master = this.findById(id);
        return master.getPadawans();
    }
}

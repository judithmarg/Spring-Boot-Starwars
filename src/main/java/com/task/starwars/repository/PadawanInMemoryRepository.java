package com.task.starwars.repository;

import com.task.starwars.entity.Padawan;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PadawanInMemoryRepository implements JediRepository<Padawan>{
    private List<Padawan> padawans = new LinkedList<>();
    private static PadawanInMemoryRepository instance;

    private PadawanInMemoryRepository() {}

    public static PadawanInMemoryRepository getInstance() {
        if(PadawanInMemoryRepository.instance == null) {
            PadawanInMemoryRepository.instance = new PadawanInMemoryRepository();
        }
        return PadawanInMemoryRepository.instance;
    }

    @Override
    public List<Padawan> findAll() {
        return new ArrayList<>(this.padawans);
    }

    @Override
    public Padawan findById(int id) {
        ArrayList<Padawan> padawanArrayList = new ArrayList<>(this.padawans);
        return padawanArrayList
                .stream()
                .filter(padawan -> padawan.getId() == id)
                .findAny()
                .orElse(null);
    }

    @Override
    public Padawan save(Padawan jedi) {
        return this.padawans.add(jedi)? jedi : null;
    }

    @Override
    public Padawan replace(int id, Padawan jedi) {
        Padawan p = findById(id);
        int indexFound = this.padawans.indexOf(p);
        this.padawans.set(indexFound, jedi);
        return indexFound > -1? jedi: null;
    }

    @Override
    public Padawan delete(int id) {
        Padawan p = findById(id);
        int indexFound = this.padawans.indexOf(p);
        return this.padawans.remove(indexFound);
    }

    @Override
    public void assign(int toId, int masterId) {
        Padawan padawanFound = findById(toId);
        padawanFound.setJediMaster(masterId);
    }
}

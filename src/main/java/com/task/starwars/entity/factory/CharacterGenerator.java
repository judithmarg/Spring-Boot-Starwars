package com.task.starwars.entity.factory;

import com.task.starwars.entity.Jedi;

public abstract class CharacterGenerator {
    abstract Jedi generateJedi(int id, String name, int missions);

    protected double getLucky(int id, String name, int missions) {
        Jedi character = generateJedi(id, name, missions);
        return character.getTotalMissions() - name.length();
    }
}

package com.task.starwars.entity.factory;

import com.task.starwars.entity.Jedi;
import com.task.starwars.entity.Master;

public class MasterGenerator extends CharacterGenerator{
    @Override
    Jedi generateJedi(int id, String name, int missions) {
        return new Master(id, name, missions, "Velocidad");
    }
}

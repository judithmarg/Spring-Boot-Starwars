package com.task.starwars.entity.factory;

import com.task.starwars.entity.Jedi;
import com.task.starwars.entity.Padawan;

public class PadawanGenerator extends CharacterGenerator{

    @Override
    Jedi generateJedi(int id, String name, int missions) {
        return new Padawan(id, name, missions, "Novato");
    }
}

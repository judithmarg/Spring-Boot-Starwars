package com.task.starwars.repository.factory;

import com.task.starwars.repository.JediRepository;
import com.task.starwars.repository.MasterInMemoryRepository;

public class MasterRepGenerator extends JediCharacterGenerator{

    @Override
    JediRepository generateJediRepository() {
        return new MasterInMemoryRepository();
    }
}

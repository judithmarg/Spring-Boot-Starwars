package com.task.starwars.service;

import com.task.starwars.dto.PadawanDto;
import com.task.starwars.dto.PadawanUpdateDto;
import com.task.starwars.entity.Padawan;
import com.task.starwars.repository.PadawanInMemoryRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

@Service
public class PadawanService {
    private PadawanInMemoryRepository repository;

    public PadawanService(PadawanInMemoryRepository repository) {
        this.repository = repository;
    }

    private PadawanDto convertToDto(Padawan padawan) {
        return new PadawanDto(
                padawan.getId(),
                padawan.getName(),
                padawan.getTotalMissions(),
                padawan.getRank()
        );
    }

    private Padawan convertToPadawan(PadawanDto padawanDto) {
        return new Padawan(
                padawanDto.id(),
                padawanDto.name(),
                padawanDto.totalMissions(),
                padawanDto.rank()
        );
    }

    public List<PadawanDto> getAllPadawans() {
        return this.repository.findAll().stream().map(this::convertToDto).toList();
    }

    public PadawanDto getPadawanById(int id) {
        return convertToDto(this.repository.findById(id));
    }

    public PadawanDto createPadawan(PadawanDto newPadawan) {
        Padawan p = this.repository.save(convertToPadawan(newPadawan));
        return convertToDto(p);
    }

    public PadawanDto updatePadawanEntirely(int id, PadawanUpdateDto updatedPadawan) {
        PadawanDto padawanFound = getPadawanById(id);
        Padawan padawan = new Padawan(
                padawanFound.id(),
                updatedPadawan.name(),
                updatedPadawan.totalMissions(),
                updatedPadawan.rank()
        );
        return convertToDto(this.repository.replace(id, padawan));
    }

    public PadawanDto updatePadawanPartially(int id, PadawanUpdateDto updatedPadawan) {
        PadawanDto padawanFound = getPadawanById(id);
        Padawan padawanToUpdate = convertToPadawan(padawanFound);
        HashMap<Runnable, Object> valuesPadawan = new HashMap<>();
        valuesPadawan.put(()-> padawanToUpdate.setName(updatedPadawan.name()), updatedPadawan.name());
        valuesPadawan.put(()-> padawanToUpdate.setTotalMissions(updatedPadawan.totalMissions()),
                updatedPadawan.totalMissions());
        valuesPadawan.put(()-> padawanToUpdate.setRank(updatedPadawan.rank()), updatedPadawan.rank());

        for (var entry : valuesPadawan.entrySet()) {
            if(entry.getValue() != null) {
                entry.getKey().run();
            }
        }
        return convertToDto(this.repository.replace(id, padawanToUpdate));
    }

    public PadawanDto deletePadawan(int id) {
        return convertToDto(this.repository.delete(id));
    }
}

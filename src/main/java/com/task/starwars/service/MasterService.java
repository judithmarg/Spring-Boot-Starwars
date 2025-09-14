package com.task.starwars.service;

import com.task.starwars.dto.MasterDto;
import com.task.starwars.dto.MasterUpdateDto;
import com.task.starwars.dto.PadawanDto;
import com.task.starwars.entity.Master;
import com.task.starwars.repository.MasterInMemoryRepository;
import com.task.starwars.repository.factory.JediRepoCharGenerator;
import com.task.starwars.repository.factory.MasterRepGenerator;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class MasterService {
    private MasterInMemoryRepository repository;

    public MasterService() {
        JediRepoCharGenerator generator = new MasterRepGenerator();
        this.repository = (MasterInMemoryRepository) generator.generateJediRepository();
    }

    private MasterDto convertToDto(Master master) {
        return new MasterDto(
                master.getId(),
                master.getName(),
                master.getTotalMissions(),
                master.getSpeciality()
        );
    }

    private Master convertToMaster(MasterDto masterDto) {
        return new Master(
                masterDto.id(),
                masterDto.name(),
                masterDto.totalMissions(),
                masterDto.speciality()
        );
    }

    public List<MasterDto> getAllMasters() {
        return this.repository.findAll().stream().map(this::convertToDto).toList();
    }

    public MasterDto getMasterById(int id) {
        return convertToDto(this.repository.findById(id));
    }

    public MasterDto createMaster(MasterDto newMaster) {
        Master p = this.repository.save(convertToMaster(newMaster));
        return convertToDto(p);
    }

    public MasterDto updateMasterEntirely(int id, MasterUpdateDto updatedMaster) {
        MasterDto masterFound = getMasterById(id);
        Master master = new Master(
                masterFound.id(),
                updatedMaster.name(),
                updatedMaster.totalMissions(),
                updatedMaster.speciality()
        );
        return convertToDto(this.repository.replace(id, master));
    }

    public MasterDto updateMasterPartially(int id, MasterUpdateDto updatedMaster) {
        MasterDto masterFound = getMasterById(id);
        Master masterToUpdate = convertToMaster(masterFound);
        HashMap<Runnable, Object> valuesMaster = new HashMap<>();
        valuesMaster.put(()-> masterToUpdate.setName(updatedMaster.name()), updatedMaster.name());
        valuesMaster.put(()-> masterToUpdate.setTotalMissions(updatedMaster.totalMissions()),
                updatedMaster.totalMissions());
        valuesMaster.put(()-> masterToUpdate.setSpeciality(updatedMaster.speciality()), updatedMaster.speciality());

        for (var entry : valuesMaster.entrySet()) {
            if(entry.getValue() != null) {
                entry.getKey().run();
            }
        }
        return convertToDto(this.repository.replace(id, masterToUpdate));
    }

    public MasterDto deleteMaster(int id) {
        return convertToDto(this.repository.delete(id));
    }

    public void assignPadawan(int id, int padawanId) {
        this.repository.assign(id, padawanId);
        PadawanService padawanService= PadawanService.getInstance();
        System.out.println("first: " + padawanService.getAllPadawans().toString());
        padawanService.assignMaster(padawanId, id);
        System.out.println("second: " + padawanService.getAllPadawans().toString());

    }
    public List<PadawanDto> getOwnPadawans(int id) {
        PadawanService padawanService= PadawanService.getInstance();
        System.out.println(padawanService.toString());
        return this.repository.getPadawans(id)
                .stream()
                .map(i -> padawanService.getPadawanById(i))
                .toList();
    }
}

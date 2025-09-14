package com.task.starwars.controller;

import com.task.starwars.dto.MasterDto;
import com.task.starwars.dto.MasterUpdateDto;
import com.task.starwars.service.MasterService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/maestros")
public class MasterController {
    private MasterService masterService;

    public MasterController(MasterService mService) {
        this.masterService = mService;
    }

    @GetMapping
    public List<MasterDto> getAllMasters() {
        return this.masterService.getAllMasters();
    }

    @GetMapping("/{id}")
    public MasterDto getMasterById(@PathVariable int id) {
        return this.masterService.getMasterById(id);
    }

    @PostMapping
    public MasterDto createMaster(@RequestBody MasterDto Master) {
        return this.masterService.createMaster(Master);
    }

    @PutMapping("/{id}")
    public MasterDto updateMasterEntirely(@PathVariable int id, @RequestBody MasterUpdateDto dto) {
        return this.masterService.updateMasterEntirely(id, dto);
    }

    @PatchMapping("/{id}")
    public MasterDto updateMasterPartially(@PathVariable int id, @RequestBody MasterUpdateDto dto) {
        return this.masterService.updateMasterPartially(id, dto);
    }

    @DeleteMapping("/{id}")
    public MasterDto deleteMaster(@PathVariable int id) {
        return this.masterService.deleteMaster(id);
    }
}

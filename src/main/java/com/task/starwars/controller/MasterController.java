package com.task.starwars.controller;

import com.task.starwars.dto.MasterDto;
import com.task.starwars.dto.MasterUpdateDto;
import com.task.starwars.dto.PadawanDto;
import com.task.starwars.service.MasterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<MasterDto>> getAllMasters() {
        return ResponseEntity.ok(this.masterService.getAllMasters());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MasterDto> getMasterById(@PathVariable int id) {
        return ResponseEntity.ok(this.masterService.getMasterById(id));
    }

    @PostMapping
    public ResponseEntity<MasterDto> createMaster(@RequestBody MasterDto Master) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.masterService.createMaster(Master));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MasterDto> updateMasterEntirely(@PathVariable int id, @RequestBody MasterUpdateDto dto) {
        return ResponseEntity.ok(this.masterService.updateMasterEntirely(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MasterDto> updateMasterPartially(@PathVariable int id, @RequestBody MasterUpdateDto dto) {
        return ResponseEntity.ok(this.masterService.updateMasterPartially(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MasterDto> deleteMaster(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(this.masterService.deleteMaster(id));
    }

    @PostMapping("/{id}/padawans/{padawanId}")
    public ResponseEntity<String> assignPadawan(@PathVariable int id, @PathVariable int padawanId) {
        this.masterService.assignPadawan(id, padawanId);
        return ResponseEntity.status(HttpStatus.CREATED).body("It was assigned succesfully");
    }

    @GetMapping("/{id}/padawans")
    public ResponseEntity<List<PadawanDto>> getOwnPadawans(@PathVariable int id) {
        return ResponseEntity.ok(this.masterService.getOwnPadawans(id));
    }

    @GetMapping("/filter-by/{speciality}")
    public ResponseEntity<List<MasterDto>> filterBySpeciality(@PathVariable String speciality) {
        return ResponseEntity.ok(this.masterService.filterBySpeciality(speciality));
    }
}

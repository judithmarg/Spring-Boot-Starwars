package com.task.starwars.controller;

import com.task.starwars.dto.PadawanDto;
import com.task.starwars.dto.PadawanUpdateDto;
import com.task.starwars.service.MasterService;
import com.task.starwars.service.PadawanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/padawans")
public class PadawanController {
    private PadawanService padawanService;

    public PadawanController(PadawanService pService) {
        this.padawanService = pService;
    }

    @GetMapping
    public List<PadawanDto> getAllPadawans() {
        return this.padawanService.getAllPadawans();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PadawanDto> getPadawanById(@PathVariable int id) {
        return ResponseEntity.ok(this.padawanService.getPadawanById(id));
    }

    @PostMapping
    public ResponseEntity<PadawanDto> createPadawan(@RequestBody PadawanDto padawan) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.padawanService.createPadawan(padawan));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PadawanDto> updatePadawanEntirely(@PathVariable int id, @RequestBody PadawanUpdateDto padawan) {
        return ResponseEntity.ok(this.padawanService.updatePadawanEntirely(id, padawan));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PadawanDto> updatePadawanPartially(@PathVariable int id, @RequestBody PadawanUpdateDto padawan) {
        return ResponseEntity.ok(this.padawanService.updatePadawanPartially(id, padawan));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PadawanDto> deletePadawan(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(this.padawanService.deletePadawan(id));
    }

    @GetMapping("filter-by/{rank}")
    public ResponseEntity<List<PadawanDto>> filterByRank(@PathVariable String rank) {
        return ResponseEntity.ok(this.padawanService.filterByRank(rank));
    }
}

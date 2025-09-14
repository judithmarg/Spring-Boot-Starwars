package com.task.starwars.controller;

import com.task.starwars.dto.PadawanDto;
import com.task.starwars.dto.PadawanUpdateDto;
import com.task.starwars.service.MasterService;
import com.task.starwars.service.PadawanService;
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
    public PadawanDto getPadawanById(@PathVariable int id) {
        return this.padawanService.getPadawanById(id);
    }

    @PostMapping
    public PadawanDto createPadawan(@RequestBody PadawanDto padawan) {
        return this.padawanService.createPadawan(padawan);
    }

    @PutMapping("/{id}")
    public PadawanDto updatePadawanEntirely(@PathVariable int id, @RequestBody PadawanUpdateDto padawan) {
        return this.padawanService.updatePadawanEntirely(id, padawan);
    }

    @PatchMapping("/{id}")
    public PadawanDto updatePadawanPartially(@PathVariable int id, @RequestBody PadawanUpdateDto padawan) {
        return this.padawanService.updatePadawanPartially(id, padawan);
    }

    @DeleteMapping("/{id}")
    public PadawanDto deletePadawan(@PathVariable int id) {
        return this.padawanService.deletePadawan(id);
    }

    @GetMapping("filter-by/{rank}")
    public List<PadawanDto> filterByRank(@PathVariable String rank) {
        return this.padawanService.filterByRank(rank);
    }
}

package com.hexaware.cricket.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.cricket.dto.PlayerDto;
import com.hexaware.cricket.entity.Player;
import com.hexaware.cricket.service.IPlayerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    @Autowired
    private IPlayerService service;

    // Add a new player
    @PostMapping("/add")
    public Player addPlayer(@Valid @RequestBody PlayerDto dto) {
        return service.create(dto);
    }

    // Update player details
    @PutMapping("/update/{id}")
    public Player updatePlayer(@PathVariable Integer id, @Valid @RequestBody PlayerDto dto) {
        return service.update(id, dto);
    }

    // Get player by ID
    @GetMapping("/getbyid/{id}")
    public Player getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    // Get all players
    @GetMapping("/getall")
    public List<Player> getAll() {
        return service.getAll();
    }

    // Delete player by ID
    @DeleteMapping("/deletebyid/{id}")
    public String deleteById(@PathVariable Integer id) {
        service.delete(id);
        return "Player with ID " + id + " deleted successfully";
    }

    @GetMapping("/totalmatches/{id}")
    public Integer getTotalMatches(@PathVariable Integer id) {
        return service.getTotalMatchesByPlayerId(id);
    }
}

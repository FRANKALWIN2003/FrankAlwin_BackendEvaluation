package com.hexaware.cricket.service;

import java.util.List;
import com.hexaware.cricket.dto.PlayerDto;
import com.hexaware.cricket.entity.Player;

public interface IPlayerService {

    Player create(PlayerDto dto);

    Player update(Integer id, PlayerDto dto);

    Player getById(Integer id);

    List<Player> getAll();

    void delete(Integer id);

    Integer getTotalMatchesByPlayerId(Integer playerId); 
}

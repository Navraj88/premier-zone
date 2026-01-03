package com.pl.premier_zone.player;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="api/version/player")
public class PlayerController {
    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    public List<Player> getPlayers(
            @RequestParam(required = false) String team,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String nation){

        if(team!=null && position!=null){
            return playerService.getPlayersByTeamAndPosition(team,position);
        }

        else if(team!=null){
            return playerService.getPlayersFromTeam(team);
        }

        else if(name!=null){
            return playerService.getPlayersByName(name);
        }

        else if(nation!=null){
            return playerService.getPlayerByNation(nation);
        }

        else if (position!=null){
            return playerService.getPlayerByPos(position);
        }
        else {
            return playerService.getPlayers();
        }
    }

    @PostMapping
    public ResponseEntity<Player> addPlayer(@RequestBody Player player){
        Player newPlayer = playerService.addPlayer(player);
        return new  ResponseEntity<>(newPlayer, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Player> updatePlayer(@RequestBody Player player){
        Player newPlayer = playerService.updatePlayer(player);
        if(newPlayer!=null){
            return new ResponseEntity<>(newPlayer, HttpStatus.OK);
        }
        return new  ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{playerName}")
    public ResponseEntity<String> deletePlayer(@PathVariable String playerName){
        playerService.deletePlayer(playerName);
        return new ResponseEntity<>("player deleted succesfully ",HttpStatus.OK);
    }

}

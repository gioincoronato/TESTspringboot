package com.example.videogames.controller;

import com.example.videogames.Videogioco;
import com.example.videogames.repository.VideogiocoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videogiochi")
public class VideogiocoController {
    private final VideogiocoRepository repository;

    public VideogiocoController(VideogiocoRepository repository){
        this.repository = repository;
    }

    // --- INIZIO ROTTE --- //

    @GetMapping
    public List<Videogioco> getAllGames(){
        return repository.findAll();
    }

    @PostMapping
    public Videogioco addGame(@RequestBody Videogioco newGame){
        return repository.save(newGame);
    }


}

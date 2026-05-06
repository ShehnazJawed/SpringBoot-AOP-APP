package com.shehnaz.controller;

import com.shehnaz.entity.Alien;
import com.shehnaz.service.IAlienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AlienController {

    @Autowired
    private IAlienService iAlienService;

    @PostMapping("/addAlien")
    public ResponseEntity<Alien> registerAlien(@RequestBody Alien alien){
        Alien response = iAlienService.registerAlien(alien);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/getAllAliens")
    public ResponseEntity<List<Alien>> getAllAlien(){
        List<Alien> allAlien = iAlienService.getAllAlien();
        return new ResponseEntity<>(allAlien,HttpStatus.OK);
    }


}

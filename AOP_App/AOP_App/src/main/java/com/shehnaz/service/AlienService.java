package com.shehnaz.service;

import com.shehnaz.entity.Alien;
import com.shehnaz.repository.IAlienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlienService implements IAlienService{

    @Autowired
    private IAlienRepository iAlienRepository;

    @Override
    public Alien registerAlien(Alien alien) {
        return iAlienRepository.save(alien);
    }

    @Override
    public List<Alien> getAllAlien() {
        return iAlienRepository.findAll();
    }
}

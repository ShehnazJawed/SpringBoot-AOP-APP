package com.shehnaz.service;

import com.shehnaz.entity.Alien;

import java.util.List;

public interface IAlienService
{
    Alien registerAlien(Alien alien);
    List<Alien> getAllAlien();

}

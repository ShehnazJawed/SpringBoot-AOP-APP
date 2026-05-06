package com.shehnaz.repository;

import com.shehnaz.entity.Alien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAlienRepository extends JpaRepository<Alien,Long> {

}

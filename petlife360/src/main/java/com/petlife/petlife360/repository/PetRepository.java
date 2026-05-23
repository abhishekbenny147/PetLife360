package com.petlife.petlife360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petlife.petlife360.entity.Pet;
import com.petlife.petlife360.entity.User;

public interface PetRepository extends JpaRepository<Pet, Long> {

    List<Pet> findByOwner(User owner);

}
package com.petlife.petlife360.service;

import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.petlife.petlife360.entity.Pet;
import com.petlife.petlife360.entity.User;
import com.petlife.petlife360.repository.PetRepository;

@Service
public class PetService {

    private final PetRepository petRepo;
    private final Random random = new Random();

    public PetService(PetRepository petRepo) {
        this.petRepo = petRepo;
    }

    public void addPet(Pet pet, User owner) {

        pet.setOwner(owner);

        String species = pet.getSpecies().toLowerCase();

        int num = random.nextInt(10) + 1;

        String image;

        switch (species) {
            case "dog":
                image = "/images/dogs/dog" + num + ".jpg";
                break;
            case "cat":
                image = "/images/cats/cat" + num + ".jpg";
                break;
            case "bird":
                image = "/images/birds/bird" + num + ".jpg";
                break;
            default:
                image = "/images/small/rabbit" + num + ".jpg";
        }

        pet.setImagePath(image);

        petRepo.save(pet);
    }

    public List<Pet> getPetsByUser(User user) {
        return petRepo.findByOwner(user);
    }
}
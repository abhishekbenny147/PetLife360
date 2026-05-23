package com.petlife.petlife360.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.petlife.petlife360.entity.Pet;
import com.petlife.petlife360.entity.User;
import com.petlife.petlife360.service.PetService;

@Controller
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/pets")
    public String pets(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null)
            return "redirect:/login";

        model.addAttribute("pets", petService.getPetsByUser(user));
        model.addAttribute("pet", new Pet());

        return "pets";
    }

    @PostMapping("/pets/add")
    public String addPet(Pet pet, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null)
            return "redirect:/login";

        petService.addPet(pet, user);

        return "redirect:/pets";
    }
}
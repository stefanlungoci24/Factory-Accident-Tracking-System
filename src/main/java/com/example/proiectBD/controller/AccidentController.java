package com.example.proiectBD.controller;

import com.example.proiectBD.model.Accident;
import com.example.proiectBD.repository.AccidentRepository;
import com.example.proiectBD.repository.AngajatiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AccidentController {

    @Autowired
    private AccidentRepository accidentRepository;

    @Autowired
    private AngajatiRepository angajatiRepository;

    // 1. Vizualizare Registru
    @GetMapping("/accidente")
    public String listAccidente(Model model) {
        model.addAttribute("accidente", accidentRepository.findAllWithDetails());
        model.addAttribute("accidentNou", new Accident());
        model.addAttribute("listaAngajati", angajatiRepository.findAllWithDepartment());
        model.addAttribute("listaZone", accidentRepository.findAllZones());
        model.addAttribute("zoneAdmin", accidentRepository.findZonesWithDepartments());
        return "accidente";
    }

    // 2. INSERT
    @PostMapping("/accidente/adauga")
    public String addAccident(@ModelAttribute("accidentNou") Accident accident) {
        accidentRepository.save(accident);
        return "redirect:/accidente";
    }

    // 3. UPDATE
    @GetMapping("/accidente/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Accident accident = accidentRepository.findById(id);
        if (accident != null) {
            model.addAttribute("accident", accident);
            model.addAttribute("listaAngajati", angajatiRepository.findAllWithDepartment());
            model.addAttribute("listaZone", accidentRepository.findAllZones());
            return "edit_accident";
        }
        return "redirect:/accidente";
    }

    @PostMapping("/accidente/update")
    public String updateAccident(@ModelAttribute("accident") Accident accident) {
        try {
            accidentRepository.update(accident);
        } catch (Exception e) {
            System.out.println("Eroare la update accident: " + e.getMessage());
        }
        return "redirect:/accidente";
    }

    // 4. DELETE
    @GetMapping("/accidente/sterge/{id}")
    public String deleteAccident(@PathVariable("id") int id) {
        try {
            accidentRepository.deleteById(id);
        } catch (Exception e) {
            System.out.println("Eroare la ștergere accident: " + e.getMessage());
        }
        return "redirect:/accidente";
    }


}
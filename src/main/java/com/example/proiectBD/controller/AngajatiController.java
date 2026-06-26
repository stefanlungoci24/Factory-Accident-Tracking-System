package com.example.proiectBD.controller;

import com.example.proiectBD.model.Angajati;
import com.example.proiectBD.repository.AngajatiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class AngajatiController {

    @Autowired
    private AngajatiRepository angajatiRepository;
    // 1. Vizualizare Registru
    @GetMapping("/angajati")
    public String listAngajati(Model model) {
        List<Angajati> lista = angajatiRepository.findAllWithDepartment();
        model.addAttribute("angajati", lista);
        return "angajati";
    }

    @GetMapping("/angajati/cautare")
    public String searchAngajati(@RequestParam("nume") String nume, Model model) {
        List<Angajati> rezultate = angajatiRepository.findByName(nume);
        model.addAttribute("angajati", rezultate);
        return "angajati";
    }
    // 2. INSERT
    @PostMapping("/angajati/adauga")
    public String addAngajat(@ModelAttribute Angajati angajat) {
        try {
            angajatiRepository.save(angajat);
            System.out.println("Salvare reusita");
        } catch (Exception e) {
            System.out.println("EROARE LA SALVARE: " + e.getMessage());
            e.printStackTrace();
        }
        return "redirect:/angajati";
    }

    // 3. DELETE
    @GetMapping("/angajati/sterge/{id}")
    public String deleteAngajat(@PathVariable("id") int id) {
        angajatiRepository.deleteById(id);
        return "redirect:/angajati";
    }
    // 4. UPDATE
    @GetMapping("/angajati/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Angajati angajat = angajatiRepository.findById(id);
        if (angajat != null) {
            model.addAttribute("angajat", angajat);
            return "edit_angajat";
        }
        return "redirect:/angajati";
    }

    @PostMapping("/angajati/update")
    public String updateAngajat(@ModelAttribute("angajat") Angajati angajat) {
        try {
            angajatiRepository.update(angajat);
        } catch (Exception e) {
            System.out.println("Eroare la update: " + e.getMessage());
        }
        return "redirect:/angajati";
    }
}
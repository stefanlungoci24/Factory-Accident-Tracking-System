package com.example.proiectBD.controller;
import com.example.proiectBD.model.UserLogin;
import com.example.proiectBD.repository.UserRepository;
import com.example.proiectBD.repository.AngajatiRepository;
import com.example.proiectBD.repository.AccidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;


@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AngajatiRepository angajatiRepository;

    @Autowired
    private AccidentRepository accidentRepository;

    @GetMapping("/")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String email,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {

        UserLogin user = userRepository.findByEmailAndPassword(email, password);

        if (user != null) {
            // Salveaza user-ul in sesiune
            session.setAttribute("loggedInUser", user.getUsername());
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Email sau parola gresita!");
            return "login";
        }
    }

    @GetMapping("/home")
    public String showHome(HttpSession session,@RequestParam(name = "minSuma", required = false, defaultValue = "0") Double minSuma,
                           Model model) {
        String username = (String) session.getAttribute("loggedInUser");
        if (username == null) return "redirect:/";

        model.addAttribute("user", username);
        // 1. Subcerere: Zone cu risc
        model.addAttribute("maxRiskZones", accidentRepository.findMaxRiskZones());

        // 2. Subcerere: Salarii peste medie
        model.addAttribute("highEarners", angajatiRepository.findHighEarners());

        // 3. Subcerere: Departamente cu risc
        model.addAttribute("riskDepts", accidentRepository.findDepartmentsWithRisks());

        // 4. Subcerere: Audit Compensatii
        model.addAttribute("compensated", angajatiRepository.findByMinCompensation(minSuma));
        model.addAttribute("currentMinSuma", minSuma);

        // 5. Interogare: Echipamente implicate in accidente
        model.addAttribute("echipamenteAccidentate", accidentRepository.findEquipmentInvolvedInAccidents());

        // 6. Interogare: Istoric compensatii angajati
        model.addAttribute("listaCompensatii", angajatiRepository.findEmployeeCompensations());
        return "home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
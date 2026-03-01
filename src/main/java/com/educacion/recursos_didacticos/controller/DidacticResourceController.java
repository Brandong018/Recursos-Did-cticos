package com.educacion.recursos_didacticos.controller;

import com.educacion.recursos_didacticos.model.DidacticResource;
import com.educacion.recursos_didacticos.repository.DidacticResourceRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/recursos")
public class DidacticResourceController {

    private final DidacticResourceRepository repo;

    // Ejercicio 1: Inyección por constructor
    public DidacticResourceController(DidacticResourceRepository repo) {
        this.repo = repo;
    }

    // Ejercicio 2: Listar recursos
    @GetMapping
public String list(Model model) {
    // CAMBIA "recursos" POR "resources"
    model.addAttribute("resources", repo.findAll()); 
    
    return "recursos/recursos-list"; 
}

  @GetMapping("/nuevo")
public String form(Model model) {
    // Usamos "resource" para que el HTML lo encuentre
    model.addAttribute("resource", new DidacticResource());
    return "recursos/recursos-form";
}

   @PostMapping
public String create(@ModelAttribute DidacticResource resource) {
    if (resource.getAvailable() == null) {
        resource.setAvailable(false);
    }
    repo.save(resource);
    return "redirect:/recursos";
}
}
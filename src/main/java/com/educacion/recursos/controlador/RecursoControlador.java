package com.educacion.recursos.controlador;

import java.util.List;
import com.educacion.recursos.modelo.Recurso;
import com.educacion.recursos.repositorio.RecursoRepositorio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/recursos")
public class RecursoControlador {
    private final RecursoRepositorio repo;

    public RecursoControlador(RecursoRepositorio repo) {
        this.repo = repo;
    }

    @GetMapping
public String list(
    @RequestParam(required = false) String tipo,
    @RequestParam(required = false) String buscar,
    Model model) {

    List<Recurso> lista;

    // Lógica de filtrado: Si el usuario eligió un tipo o escribió algo
    if (tipo != null && !tipo.isEmpty()) {
        lista = repo.findByTipo(tipo);
    } else if (buscar != null && !buscar.isEmpty()) {
        lista = repo.findByTituloContainingIgnoreCase(buscar);
    } else {
        // Si no hay filtros, muestra todo como antes
        lista = repo.findAll();
    }

    // "resources" debe ser el nombre que usas en el th:each de tu HTML
    model.addAttribute("resources", lista); 
    return "recursos/lista"; // Asegúrate que esta ruta sea la correcta a tu HTML
}

    @GetMapping("/impresion")
    public String impresion(Model model) {
        model.addAttribute("resources", repo.findAll());
        return "recursos/recursos-impresion";
    }

    @GetMapping("/creditos")
    public String creditos(Model model) {
        model.addAttribute("creditos", "Desarrollado por el equipo de educación");
        return "recursos/recursos-creditos";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("resource", new Recurso());
        return "recursos/recursos-formulario";
    }

    @PostMapping
    public String create(@ModelAttribute Recurso resource) {
        if (resource.getDisponible() == null) {
            resource.setDisponible(false);
        }
        repo.save(resource);
        return "redirect:/recursos";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        Recurso resource = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("resource", resource);
        return "recursos/recursos-formulario";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Recurso resource) {
        resource.setId(id);
        if (resource.getDisponible() == null) {
            resource.setDisponible(false);
        }
        repo.save(resource);
        return "redirect:/recursos";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/recursos";
    }

    @GetMapping("/login")
public String login() {
    return "login"; // Esto busca el archivo login.html
}

    @GetMapping("/estadisticas")
public String mostrarEstadisticas(Model model) {
    // 1. Contamos los recursos por tipo usando los métodos del Repositorio
    long conteoVideos = repo.countByTipo("Video");
    long conteoLibros = repo.countByTipo("Libro");
    long conteoArticulos = repo.countByTipo("Articulo");
    long totalGeneral = repo.count();

    // 2. Pasamos los números al HTML (Ejercicio 8)
    model.addAttribute("videos", conteoVideos);
    model.addAttribute("libros", conteoLibros);
    model.addAttribute("articulos", conteoArticulos);
    model.addAttribute("total", totalGeneral);

    return "recursos/estadisticas"; // Nombre del archivo HTML
}
}

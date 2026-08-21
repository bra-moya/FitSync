package com.gimnasio.gestion_gimnasio.controller;

import com.gimnasio.gestion_gimnasio.model.Entrenador;
import com.gimnasio.gestion_gimnasio.service.EntrenadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/entrenadores")
public class EntrenadorController {

    @Autowired
    private EntrenadorService entrenadorService;

    @GetMapping
    public String listarEntrenadores(Model model) {
        model.addAttribute("titulo", "Entrenadores");
        model.addAttribute("listaEntrenadores", entrenadorService.listarEntrenadores());
        return "entrenadores/listado";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        return "entrenadores/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("entrenador", entrenadorService.obtenerEntrenadorPorId(id));
        return "entrenadores/formulario";
    }

    @PostMapping("/guardar")
    public String guardarEntrenador(@Valid @ModelAttribute("entrenador") Entrenador entrenador, BindingResult resultado) {
        if (resultado.hasErrors()) {
            return "entrenadores/formulario";
        }
        entrenadorService.guardarEntrenador(entrenador);
        return "redirect:/entrenadores";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarEntrenador(@PathVariable Long id) {
        entrenadorService.eliminarEntrenador(id);
        return "redirect:/entrenadores";
    }
}

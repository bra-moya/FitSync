package com.gimnasio.gestion_gimnasio.controller;

import com.gimnasio.gestion_gimnasio.model.Membresia;
import com.gimnasio.gestion_gimnasio.service.MembresiaService;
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
@RequestMapping("/membresias")
public class MembresiaController {

    @Autowired
    private MembresiaService membresiaService;

    @GetMapping
    public String listarMembresias(Model model) {
        model.addAttribute("titulo", "Planes de membresia");
        model.addAttribute("listaMembresias", membresiaService.listarMembresias());
        return "membresias/listado";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("membresia", new Membresia());
        return "membresias/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("membresia", membresiaService.obtenerMembresiaPorId(id));
        return "membresias/formulario";
    }

    @PostMapping("/guardar")
    public String guardarMembresia(@Valid @ModelAttribute("membresia") Membresia membresia, BindingResult resultado) {
        if (resultado.hasErrors()) {
            return "membresias/formulario";
        }
        membresiaService.guardarMembresia(membresia);
        return "redirect:/membresias";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarMembresia(@PathVariable Long id) {
        membresiaService.eliminarMembresia(id);
        return "redirect:/membresias";
    }
}

package com.gimnasio.gestion_gimnasio.controller;

import com.gimnasio.gestion_gimnasio.service.InscripcionService;
import com.gimnasio.gestion_gimnasio.service.MembresiaService;
import com.gimnasio.gestion_gimnasio.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/inscripciones")
public class InscripcionController {

    @Autowired
    private InscripcionService inscripcionService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private MembresiaService membresiaService;

    @GetMapping
    public String listarInscripciones(Model model) {
        model.addAttribute("titulo", "Inscripciones a membresias");
        model.addAttribute("listaInscripciones", inscripcionService.listarInscripciones());
        return "inscripciones/listado";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("listaUsuarios", usuarioService.listarUsuarios());
        model.addAttribute("listaMembresias", membresiaService.listarMembresias());
        return "inscripciones/formulario";
    }

    @PostMapping("/guardar")
    public String inscribirCliente(@RequestParam Long idUsuario,
                                    @RequestParam Long idMembresia,
                                    @RequestParam String metodoPago) {
        inscripcionService.inscribirCliente(idUsuario, idMembresia, metodoPago);
        return "redirect:/inscripciones";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarInscripcion(@PathVariable Long id) {
        inscripcionService.eliminarInscripcion(id);
        return "redirect:/inscripciones";
    }
}

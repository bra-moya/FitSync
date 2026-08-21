package com.gimnasio.gestion_gimnasio.controller;

import com.gimnasio.gestion_gimnasio.model.Usuario;
import com.gimnasio.gestion_gimnasio.repository.RolRepository;
import com.gimnasio.gestion_gimnasio.service.UsuarioService;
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
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolRepository rolRepository;

    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("titulo", "Usuarios del sistema");
        model.addAttribute("listaUsuarios", usuarioService.listarUsuarios());
        return "usuarios/listado";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("listaRoles", rolRepository.findAll());
        return "usuarios/formulario";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@Valid @ModelAttribute("usuario") Usuario usuario, BindingResult resultado,
                                  @RequestParam Long idRol, Model model) {
        if (resultado.hasErrors()) {
            model.addAttribute("listaRoles", rolRepository.findAll());
            return "usuarios/formulario";
        }
        usuario.setRol(rolRepository.findById(idRol).orElseThrow());
        usuarioService.guardarUsuario(usuario);
        return "redirect:/usuarios";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
        return "redirect:/usuarios";
    }
}

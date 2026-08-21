package com.gimnasio.gestion_gimnasio.controller;

import com.gimnasio.gestion_gimnasio.model.Usuario;
import com.gimnasio.gestion_gimnasio.service.InscripcionService;
import com.gimnasio.gestion_gimnasio.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MiMembresiaController {

    @Autowired
    private InscripcionService inscripcionService;

    @Autowired
    private UsuarioService usuarioService;

    // El usuario autenticado solo puede ver SUS PROPIAS inscripciones: se busca su
    // Usuario a partir del email de la sesion (Authentication), nunca por un id que
    // venga del cliente, para que un Cliente no pueda ver membresias de otro.
    @GetMapping("/mi-membresia")
    public String verMiMembresia(Model model, Authentication authentication) {
        String email = authentication.getName();
        Usuario usuario = usuarioService.obtenerUsuarioPorEmail(email);

        model.addAttribute("titulo", "Mi membresia");
        model.addAttribute("usuario", usuario);
        if (usuario != null) {
            model.addAttribute("listaInscripciones",
                    inscripcionService.listarInscripcionesPorUsuario(usuario.getIdUsuario()));
        }
        return "inscripciones/mi-membresia";
    }
}

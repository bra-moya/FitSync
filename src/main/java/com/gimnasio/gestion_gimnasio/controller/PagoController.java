package com.gimnasio.gestion_gimnasio.controller;

import com.gimnasio.gestion_gimnasio.service.InscripcionService;
import com.gimnasio.gestion_gimnasio.service.PagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @Autowired
    private InscripcionService inscripcionService;

    @GetMapping
    public String listarPagos(Model model) {
        model.addAttribute("titulo", "Historial de pagos");
        model.addAttribute("listaPagos", pagoService.listarPagos());
        model.addAttribute("totalIngresos", pagoService.calcularTotalIngresos());
        return "pagos/listado";
    }

    @GetMapping("/renovar")
    public String mostrarFormularioRenovacion(Model model) {
        model.addAttribute("listaInscripciones", inscripcionService.listarInscripciones());
        return "pagos/formulario";
    }

    @PostMapping("/guardar")
    public String registrarRenovacion(@RequestParam Long idInscripcion, @RequestParam String metodoPago) {
        pagoService.registrarPagoRenovacion(idInscripcion, metodoPago);
        return "redirect:/pagos";
    }
}

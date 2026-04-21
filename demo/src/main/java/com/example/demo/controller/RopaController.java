package com.example.demo.controller;

import com.example.demo.model.Prenda;
import com.example.demo.repository.PrendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class RopaController {

    @Autowired
    private PrendaRepository repository;

    // Método para calcular estadísticas y enviarlas a la vista
    private void prepararModelo(Model model) {
        List<Prenda> lista = repository.findAll();
        
        int totalUnidades = lista.stream()
                .mapToInt(p -> p.getCantidad() != null ? p.getCantidad() : 0)
                .sum();

        double valorTotal = lista.stream()
                .mapToDouble(p -> (p.getPrecio() != null ? p.getPrecio() : 0.0) * (p.getCantidad() != null ? p.getCantidad() : 0))
                .sum();

        model.addAttribute("listaPrendas", lista);
        model.addAttribute("totalUnidades", totalUnidades);
        model.addAttribute("valorTotal", valorTotal);
    }

    @GetMapping("/")
    public String home(Model model) {
        prepararModelo(model);
        return "index";
    }

    // Este método se activa al dar clic en "Guardar"
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Prenda prenda) {
        repository.save(prenda); // Guarda en la base de datos H2
        return "redirect:/"; // Recarga la página para mostrar los cambios
    }
}
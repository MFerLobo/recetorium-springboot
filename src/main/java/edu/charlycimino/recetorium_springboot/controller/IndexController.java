/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.charlycimino.recetorium_springboot.controller;

import edu.charlycimino.recetorium_springboot.entity.Receta;
import edu.charlycimino.recetorium_springboot.service.RecetaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {
    @Autowired 
    private RecetaService recetaService;
    @GetMapping("/")
    public String index(Model model) { 
        List<Receta> ultimasRecetas = recetaService.obtenerRecetas(0, 6).getContent();
        model.addAttribute("recetas", ultimasRecetas); 
        return "index"; 
    }
}
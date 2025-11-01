/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.charlycimino.recetorium_springboot.controller;

import edu.charlycimino.recetorium_springboot.entity.Receta;
import edu.charlycimino.recetorium_springboot.service.RecetaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller 
public class RecetaController { 
 
    @Autowired 
    private RecetaService recetaService; 
 
    @GetMapping("/recetas") 
    public String listRecetas(Model model,  
        @PageableDefault(size = 9, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) { 
         
        Page<Receta> paginaRecetas = recetaService.obtenerRecetas(pageable); 
        model.addAttribute("paginaRecetas", paginaRecetas); 
         
        return "recetas/list"; 
    } 
    
    //Página individual de la recenta
    @GetMapping("/recetas/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {

        Receta receta = recetaService.obtenerRecetaPorId(id);

        if (receta == null) {
            return "redirect:/recetas?error=notfound"; // opcional
        }

        model.addAttribute("receta", receta);
        return "recetas/detalle"; // nueva vista
    }
} 

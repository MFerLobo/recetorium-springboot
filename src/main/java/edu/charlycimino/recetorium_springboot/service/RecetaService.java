/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.charlycimino.recetorium_springboot.service;

import edu.charlycimino.recetorium_springboot.entity.Receta;
import edu.charlycimino.recetorium_springboot.repository.RecetaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 *
 * @author Usuario
 */
@Service
public class RecetaService {
    @Autowired 
    private RecetaRepository recetaRepository; 
 
    public Page<Receta> obtenerRecetas(int page, int size) { 
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());      
        return obtenerRecetas(pageable); 
    }
        
    public Page<Receta> obtenerRecetas(Pageable pageable) { 
        return recetaRepository.findAll(pageable); 
    }  
    
    public Receta obtenerRecetaPorId(Long id) { 
        return recetaRepository.findById(id).orElse(null); 
    } 
}

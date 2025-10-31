/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.charlycimino.recetorium_springboot.repository;

import edu.charlycimino.recetorium_springboot.entity.Receta; 
import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository; 
/**
 *
 * @author Usuario
 */
@Repository 
public interface RecetaRepository extends JpaRepository<Receta, Long> { 
    
}

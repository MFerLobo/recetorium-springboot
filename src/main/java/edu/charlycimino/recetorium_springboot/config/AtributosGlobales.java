/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.charlycimino.recetorium_springboot.config;

import java.time.Year;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/*
Controler advice que devuelve ciertos atributos globales. es chequeado antes de renderizar cualquier vista.
 */
@ControllerAdvice
public class AtributosGlobales {
    
    @ModelAttribute("currentYear") //coloca el año en esa "variable" global, que despues pueden tomar los index.
    public int getCurrentYear(){
        return Year.now().getValue();
    }
}

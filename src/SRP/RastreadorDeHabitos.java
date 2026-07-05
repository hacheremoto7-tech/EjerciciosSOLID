/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SRP;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Maycol Martinez
 */
public class RastreadorDeHabitos {
    private List<String> habitos = new ArrayList<>();

    public void agregarHabito(String habito) { 
        habitos.add(habito); 
    }

    public List<String> obtenerHabitos() { 
        return habitos; 
    }
}


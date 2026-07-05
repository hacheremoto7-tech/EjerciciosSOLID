/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OCP;

import java.util.List;

/**
 *
 * @author Maycol Martinez
 */
public class GestorDePresupuesto {
    public double calcularGastoTotal(List<ISuscripcion> suscripciones) {
        double total = 0;
        for (ISuscripcion sub : suscripciones) { 
            total += sub.obtenerCostoMensual(); 
        }
        return total;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DIP;

/**
 *
 * @author Maycol Martinez
 */
public class MiRutinaMatutina {
    private IFuenteDeCafe cafetera;
    
    public MiRutinaMatutina(IFuenteDeCafe cafetera) { 
        this.cafetera = cafetera; 
    }
    
    public void despertarYTomarCafe() { 
        cafetera.prepararCafe(); 
    }
}

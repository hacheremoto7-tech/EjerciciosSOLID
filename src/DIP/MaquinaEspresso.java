/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DIP;

/**
 *
 * @author Maycol Martinez
 */
public class MaquinaEspresso implements IFuenteDeCafe{

    @Override
    public void prepararCafe() {
        System.out.println("Extrayendo espresso..."); 
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LSP;

/**
 *
 * @author Maycol Martinez
 */
public class Coche implements ITransporteMotorizado {

    @Override
    public void encenderMotor() {
        System.out.println("Motor encendido."); 
    }

    @Override
    public void moverse() {
        System.out.println("Conduciendo..."); 
    }
}

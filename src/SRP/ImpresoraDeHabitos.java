/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SRP;

/**
 *
 * @author Maycol Martinez
 */
public class ImpresoraDeHabitos {
  public void imprimirReporte(RastreadorDeHabitos rastreador) {
        System.out.println("--- Mis Habitos ---");
        for (String habito : rastreador.obtenerHabitos()) {
            System.out.println("- " + habito);
        }
    }
}

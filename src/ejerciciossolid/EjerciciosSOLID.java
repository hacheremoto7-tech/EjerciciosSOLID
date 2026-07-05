/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciossolid;

import DIP.IFuenteDeCafe;
import DIP.MaquinaEspresso;
import DIP.MiRutinaMatutina;
import LSP.Bicicleta;
import LSP.ITransporte;
import OCP.GestorDePresupuesto;
import OCP.ISuscripcion;
import OCP.Netflix;
import OCP.Spotify;
import SRP.ImpresoraDeHabitos;
import SRP.RastreadorDeHabitos;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Maycol Martinez
 */
public class EjerciciosSOLID {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    System.out.println(">> Probando SRP");
        RastreadorDeHabitos rastreador = new RastreadorDeHabitos();
        rastreador.agregarHabito("Estudiar patrones de disenio");
        rastreador.agregarHabito("Revisar base de datos");
        ImpresoraDeHabitos impresora = new ImpresoraDeHabitos();
        impresora.imprimirReporte(rastreador);

        // Prueba OCP
        System.out.println("\n>> Probando OCP");
        List<ISuscripcion> misSuscripciones = new ArrayList<>();
        misSuscripciones.add(new Netflix());
        misSuscripciones.add(new Spotify());
        GestorDePresupuesto gestor = new GestorDePresupuesto();
        System.out.println("Gasto total en suscripciones: $" + gestor.calcularGastoTotal(misSuscripciones));

        // Prueba LSP
        System.out.println("\n>> Probando LSP");
        ITransporte miBici = new Bicicleta();
        miBici.moverse();

        // Prueba DIP
        System.out.println("\n>> Probando DIP");
        IFuenteDeCafe miCafetera = new MaquinaEspresso();
        MiRutinaMatutina rutina = new MiRutinaMatutina(miCafetera);
        rutina.despertarYTomarCafe();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejemplo2;

public class Analista extends Empleado implements HablarCliente,Cafeteria{
    private int proyectos;

    public Analista() {
    }

    public Analista(String nombre, double sueldo) {
        super(nombre, sueldo);
    }

   
    public Analista(int proyectos, String nombre, double sueldo) {
        super(nombre, sueldo);
        this.proyectos = proyectos;
    }

    @Override
    public void calcularSueldo() {
        
    }

    @Override
    public void saludar() {
        System.out.println("Soy un analista");
    }

    @Override
    public void discutir() {
        System.out.println("No me pagas por esto");
    }

    @Override
    public void negociar() {
        System.out.println("Lo voy a gestionar con los programadores");
    }

    @Override
    public void tomarCafe() {
        System.out.println("Que rico está el café con leche de soja");
    }
    
}

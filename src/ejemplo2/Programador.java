/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejemplo2;

public class Programador extends Empleado implements Cafeteria{
    private int horas;

    public Programador() {
    }

    public Programador(String nombre, double sueldo) {
        super(nombre, sueldo);
    }

    public Programador(int horas, String nombre, double sueldo) {
        super(nombre, sueldo);
        this.horas = horas;
    }

    @Override
    public String toString() {
        return "Programador{" + "horas=" + horas + '}';
    }

    @Override
    public void calcularSueldo() {
        
    }

    @Override
    public void saludar() {
        System.out.println("Soy un programador");
    }

    @Override
    public void tomarCafe() {
        System.out.println("Lo mejor del primer café, es que luego le sigue otro");
    }
    
}

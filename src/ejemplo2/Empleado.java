/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejemplo2;

// Plantilla incompleta de las clases que van a heredar de ella

public abstract class Empleado {
    private String nombre;
    private double sueldo;

    public Empleado() {
    }

    public Empleado(String nombre, double sueldo) {
        this.nombre = nombre;
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return "Empleado{" + "nombre=" + nombre + ", sueldo=" + sueldo + '}';
    }
    
    // Métodos que de forma obligada se tiene que implementar en todas las clases que hereden
    public abstract void calcularSueldo();
    public abstract void saludar();
}

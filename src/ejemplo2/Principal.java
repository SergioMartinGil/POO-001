/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejemplo2;

public class Principal {
    public static void main(String[] args) {
        Empresa e = new Empresa("Zara Home");
        Programador p1 = new Programador(5,"Jose",1500.0);
        Analista a1 = new Analista(3, "Maria", 1800.0);
        
        // No quiero construir Empleado => clase abstracta
        Empleado e1 = new Analista("Antonio", 1900.0);
        
        e.addEmpleado(p1);
        e.addEmpleado(a1);
        e.addEmpleado(e1);
        
        for (Empleado emp : e.getEmpleado()) {
            emp.saludar(); // Sé que es de la clase abstracta... está implementado
        }
    }
}

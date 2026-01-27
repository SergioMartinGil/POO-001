/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejemplo2;
import java.util.ArrayList;
public class Empresa {
    private String nombre;
    private ArrayList<Empleado> empleados;
    
    public Empresa(){
        empleados = new ArrayList<>();
    }

    public Empresa(String nombre) {
        this.nombre = nombre;
        empleados = new ArrayList<>();
    }
    
    public void addEmpleado(Empleado e){
        empleados.add(e);
    }

    public ArrayList<Empleado> getEmpleado() {
        return empleados;
    }
    
    
}

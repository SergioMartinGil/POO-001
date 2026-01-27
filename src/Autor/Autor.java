/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Autor;


public class Autor {
    private String nombre;
    private String nacionalidad;
    private String fechadenacimiento;
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getFechadenacimiento() {
        return fechadenacimiento;
    }

    public void setFechadenacimiento(String fechadenacimiento) {
        this.fechadenacimiento = fechadenacimiento;
    }
    public void visualizarAutor(){
        System.out.println("El nombre del autor es: "+nombre);
        System.out.println("Su nacionalidad es: "+nacionalidad);
        System.out.println("Fecha de nacimiento: "+fechadenacimiento);
    }
    public void  imprimirAutor(){
        System.out.println();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Metodos;

/**

 */

public class Pelicula {
    // Atributos
    private String titulo;
    private int minuto;
    private int minutoActual;
    // La variable pertenece a la clase, no al objeto
    private static int contador;
    // getters y setters
    
    public static int getContador() {
    return contador;
}
     public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public int getMinutoActual() {
        return minutoActual;
    }
/*
    public void setMinutoActual(int minutoActual) {
        this.minutoActual = minutoActual;
    }
*/
    
    // Contructores
    public Pelicula(){
        contador++;
    }
    
    public Pelicula(String titulo, int minuto) {
        this.titulo = titulo;
        this.minuto = minuto;
        // empezamos en el minuto 0
        minutoActual = 0;
        contador++;
    }
    // Métodods propios
    public void avanzarMinuto(){
        // incrementar el minuto
        minutoActual++;
    }
    // Avanzar sobre el reproductor
    // Lo cambiamos a private
    // He decidido que no acceda desde el objeto
    private void avanzarMinuto(int minutos){
        minutoActual += minutos;
    }
    
    // Avanzar capítulo, para mí son 20 minutos
    public void avanzarCapitulo(){
        avanzarMinuto(20); // Solo se accede desde la clase
    }
}

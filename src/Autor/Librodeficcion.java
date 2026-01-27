/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Autor;

public class Librodeficcion extends Libro {
    private String genero;
    
    public Librodeficcion(){
        
    }
    public Librodeficcion(String titulo, String autor, int publicacion, String genero){
        super(titulo,autor,publicacion);
        this.genero = genero;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    
}

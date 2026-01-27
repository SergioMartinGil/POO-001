/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private int numpaginas;
    private boolean estadolibro;
    
    public Libro(){
        
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumpaginas() {
        return numpaginas;
    }

    public void setNumpaginas(int numpaginas) {
        this.numpaginas = numpaginas;
    }

    public boolean isEstadolibro() {
        return estadolibro;
    }

    public void setEstadolibro(boolean estadolibro) {
        this.estadolibro = estadolibro;
    }
    
    public void prestarLibro(){
        if (estadolibro==true) {
            System.out.println("El libro esta en la biblioteca");
        }else{
            System.out.println("No está en la biblioteca");
        }
    }
    
    public void devolverLibro(){
        if (estadolibro==true) {
            System.out.println("No se puede devolver, porque se encuentra en la biblioteca");
        }else{
            System.out.println("Se puede devolver, porque no está en la biblioteca");
        }
    }
    
    @Override
    public String toString() {
        return "Libro{" + "titulo=" + titulo + ", autor=" + autor + ", numpaginas=" + numpaginas + ", estadolibro=" + estadolibro + '}';
    }
}

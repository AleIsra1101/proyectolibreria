/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Libreria;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user
 */
public class visualOperaciones {
    List<Libro>listaLibro;
    List<Usuario>listaUsuario;

    public visualOperaciones() {
        listaLibro=new ArrayList<>();
        listaUsuario=new ArrayList<>();
    }
     public void registrarLibro(String titulo,String autor,String categoria,String codigo){
        Libro obj=new Libro(titulo,autor,categoria,codigo);
        listaLibro.add(obj);
         System.out.println("Libros registrados");
    }

    public List<Libro> getListaLibro() {
        return listaLibro;
    }

    public void setListaLibro(List<Libro> listaLibro) {
        this.listaLibro = listaLibro;
    }

    public List<Usuario> getListaUsuario() {
        return listaUsuario;
    }

    public void setListaUsuario(List<Usuario> listaUsuario) {
        this.listaUsuario = listaUsuario;
    }
     
    
}

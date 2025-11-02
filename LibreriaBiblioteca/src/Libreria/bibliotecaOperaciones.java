/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Libreria;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author user
 */
public class bibliotecaOperaciones {
    List<Libro>listaLibro;
    List<Usuario>listaUsuario;
Scanner leer=new Scanner(System.in);
    public bibliotecaOperaciones() {
    listaLibro=new ArrayList<>();
    listaUsuario=new ArrayList<>();
    
    
    }
    public void registrarLibro(){
        Libro obj=new Libro();
        obj.registroLibro();
        listaLibro.add(obj);
    }
    public void registrarUsuario(){
        Usuario obj=new Usuario();
        obj.registro();
        listaUsuario.add(obj);
    }
    public void mostrarLibros(){
        if(!listaLibro.isEmpty()){
            System.out.println("LIBROS REGISTRADOS");
            for (Libro li : listaLibro) {
                li.mostrarLibro();
                System.out.println("------------");
            }
        }else{
            System.out.println("No se tienen libros");
        }
    }
    public void mostrarUsuarios(){
        if(!listaUsuario.isEmpty()){
            System.out.println("USUARIOS REGISTRADOS");
            for (Usuario us : listaUsuario) {
                us.mostrar();
                System.out.println("-----------");
            }
        }else{
            System.out.println("No se tienen usuarios registrados");
        }
    }

   
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Libreria;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class Libro {
    private String titulo;
    private String autor;
    private String categoria;
    private String id;
    private boolean disponible=true;
    Scanner leer=new Scanner(System.in);

    public Libro() {
    }
//constructores
    public Libro(String titulo, String autor, String categoria, String id) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.id = id;
    }
    //metodos
    public void registroLibro(){
        System.out.println("Digite el titulo de libro");
        this.titulo=leer.nextLine();
        System.out.println("Digite el autor del libro");
        this.autor=leer.nextLine();
        System.out.println("Digite el codigo del libro");
        this.id=leer.nextLine();
        System.out.println("Digite la categoria del libro");
        leer.nextLine();
        this.categoria=leer.nextLine();
       this.disponible=true;
        System.out.println("Registro correcto");
    }
    public void mostrarLibro(){
          System.out.println("ID: " + this.id);
        System.out.println("TITULO: " + this.titulo);
        System.out.println("AUTOR: " + this.autor);
        System.out.println("CATEGORIA: " + this.categoria);
        System.out.println("ESTADO: " + (this.disponible ? " DISPONIBLE" : " PRESTADO"));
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

   

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
}

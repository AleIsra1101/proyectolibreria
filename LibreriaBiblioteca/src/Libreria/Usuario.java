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
public class Usuario {
     private int id;
    private String nombre;
    private String edad;
    private String telefono;
    private int prestamosActivos;
    Scanner leer=new Scanner(System.in);

    public Usuario() {
    }

    public Usuario(int id, String nombre, String edad, String telefono, int prestamosActivos) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.prestamosActivos = prestamosActivos;
    }
    public void registro() {
        System.out.println("--- REGISTRO DE NUEVO USUARIO ---");
        System.out.println("Digite el nombre completo:");
        this.nombre = leer.nextLine();
        System.out.println("Digite su edad:");
        this.edad = leer.nextLine();
        System.out.println("Digite el teléfono:");
        this.telefono = leer.nextLine();
        this.prestamosActivos = 0;
        System.out.println("Usuario registrado correctamente");
    }
      public void mostrar() {
        System.out.println("ID: " + this.id);
        System.out.println("NOMBRE: " + this.nombre);
        System.out.println("EDAD: " + this.edad);
        System.out.println("TELÉFONO: " + this.telefono);
        System.out.println("PRÉSTAMOS ACTIVOS: " + this.prestamosActivos);
    }
        public boolean puedePrestar() {
        return prestamosActivos < 3;
    }
    
    public void incrementarPrestamo() {
        if (prestamosActivos < 3) {
            prestamosActivos++;
        }
    }
    
    public void decrementarPrestamo() {
        if (prestamosActivos > 0) {
            prestamosActivos--;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getPrestamosActivos() {
        return prestamosActivos;
    }

    public void setPrestamosActivos(int prestamosActivos) {
        this.prestamosActivos = prestamosActivos;
    }
    
}

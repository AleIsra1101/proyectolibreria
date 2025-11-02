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
public class Libreria {
    public static void main(String[] args) {
        
   
        bibliotecaOperaciones operacion=new bibliotecaOperaciones();
        Scanner leer= new Scanner(System.in);
        int opc;
        boolean continuar = true;
        
        do {
            System.out.println("\n----- MENU DE OPCIONES BIBLIOTECA -----");
            System.out.println("1. Registrar nuevo libro");
            System.out.println("2. Registrar nuevo usuario");
            System.out.println("3. Mostrar todos los libros");
            System.out.println("4. Mostrar todos los usuarios");
            System.out.println("5. Buscar libro");
            System.out.println("6. Prestar libro");
            System.out.println("7. Devolver libro");
            System.out.println("8. Generar reporte");
            System.out.println("9. Salir");
            System.out.println("Digite una opcion:");
            opc = leer.nextInt();
            
            switch (opc) {
                case 1:
                    operacion.registrarLibro();
                    break;
                case 2:
                    operacion.registrarUsuario();
                    break;
                case 3:
                    operacion.mostrarLibros();
                    break;
                case 4:
                    operacion.mostrarUsuarios();
               
                case 9:
                    continuar = false;
                    System.out.println(" Gracias por usar el sistema");
                    break;
                default:
                    System.out.println(" Opción inválida, intente nuevamente");
                    break;
            }
        } while(continuar);
        
      
    }
}
    


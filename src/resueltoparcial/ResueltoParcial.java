/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package resueltoparcial;

import java.util.Scanner;
import resueltoparcial.clases.ListaDeTareas;
import resueltoparcial.clases.Tarea;

/**
 *
 * @author rusok
 */
public class ResueltoParcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int eleccion = 0;
        ListaDeTareas ldt = new ListaDeTareas();
        do{
            System.out.println("1. Agregar\n2. Eliminar\n3. Listar\n4. Marcar completado\n0. Salir");
            eleccion = Integer.parseInt(leer.nextLine());
            
            // Acciones a realizar
            switch(eleccion){
                case 1:
                    System.out.println("Ingrese numero");
                    int num = Integer.parseInt(leer.nextLine());
                    System.out.println("Ingrese nombre");
                    String nom = leer.nextLine();
                    System.out.println("Ingrese descripcion");
                    String desc = leer.nextLine();
                    Tarea t = new Tarea(num, nom, desc);
                    ldt.agregarTarea(t);
                    break;
                case 2:
                    System.out.println("Ingrese numero a eliminar");
                    num = Integer.parseInt(leer.nextLine());
                    ldt.eliminarTarea(num);
                    break;
                case 3:
                    for(Tarea t2 : ldt.getTareas()){
                        System.out.println(t2);
                    }
                    break;
                case 4:
                    System.out.println("Ingrese numero a completar");
                    num = Integer.parseInt(leer.nextLine());
                    ldt.marcarCompletado(num);
                    break;
                default:
                    break;
            }
            
        }while(eleccion != 0);
    }
    
}

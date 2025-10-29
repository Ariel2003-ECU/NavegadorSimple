/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package grupobananero.navegacionwebarielbustos;
import java.util.Scanner;

/**
 *
 * @author Ariel Bustos
 */
public class NavegacionWebArielBustos {

    public static void main(String[] args) {
        Navegador navegador=new Navegador();
        Scanner sc=new Scanner(System.in);
        int opcion;
        
        do{
            System.out.println("==Navegador Simple y mugriento==");
            System.out.println("1. Visitar nueva página");
            System.out.println("2. Atrás");
            System.out.println("3. Adelante");
            System.out.println("4. Mostrar Estado");
            System.out.println("5. Salir");
            System.out.println("Elige una opción");
            opcion=sc.nextInt();
            sc.nextLine();
            
            switch(opcion){
                case 1:
                    System.out.println("Ingrese la URL: ");
                    String url=sc.nextLine();
                    navegador.Visitar(url);
                    break;
                case 2:
                    navegador.Atras();
                    break;
                case 3:
                    navegador.Adelante();
                    break;
                case 4:
                    navegador.MostrarEstado();
                case 5:
                    System.out.println("Saliendo del navegador...");
                    break;
                default:
                    System.out.println("Opción no valida");
            }
        } while (opcion!=5);
        sc.close();
    }
}

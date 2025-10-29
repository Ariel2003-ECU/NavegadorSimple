/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grupobananero.navegacionwebarielbustos;

/**
 *
 * @author ADMIN
 */
public class Navegador {
    private String PaginaActual;
    private Historial historial;
    
    public Navegador(){
    PaginaActual="Inicio";
    historial=new Historial();
    }
    
    public void Visitar(String NuevaPagina){
    if(PaginaActual!=null){
        historial.AgregarAtras(NuevaPagina);
    }
    PaginaActual=NuevaPagina;
    historial.LimpiarAdelante();
        System.out.println("Visitando: "+PaginaActual);
    }
    
    public void Atras(){
    if(historial.HayAtras()){
    historial.AgregarAdelante(PaginaActual);
    PaginaActual= historial.Retroceder();
        System.out.println("Retrocediendo a: " +PaginaActual);
    }else{
        System.out.println("No hay paginas anteriores");
        }
    }
    
    public void Adelante(){
    if(historial.HayAdelante()){
    historial.AgregarAtras(PaginaActual);
    PaginaActual=historial.Avanzar();
        System.out.println("Avanzando a: ");
    }else{
        System.out.println("No hay paginas posteriores");}
    }
    
    public void MostrarEstado(){
        System.out.println("\n--- Estado del navegador ---");
        System.out.println("Página actual: "+PaginaActual);
        System.out.println("Historial Atrás: "+historial.getAtras());
        System.out.println("Historial Adelante: "+historial.getAdelante());
        System.out.println("----------------------------\n");
    }
}

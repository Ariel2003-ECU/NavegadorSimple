/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grupobananero.navegacionwebarielbustos;
import java.util.Stack;
/**
 *
 * @author ADMIN
 */
public class Historial {
    private Stack<String> Adelante;
    private Stack<String> Atras;

    public Historial() {
        Adelante= new Stack<>();
        Atras= new Stack<>();
    }
    //Setters and Getters

    public Stack<String> getAdelante() {
        return Adelante;
    }

    public Stack<String> getAtras() {
        return Atras;
    }

    public void setAdelante(Stack<String> Adelante) {
        this.Adelante = Adelante;
    }

    public void setAtras(Stack<String> Atras) {
        this.Atras = Atras;
    }
    
    //Metodos
    
    public void AgregarAdelante(String Pagina){
        Adelante.push(Pagina);
    }
    
    public void AgregarAtras(String Pagina){
        Atras.push(Pagina);
    }
    
    public String Avanzar(){
    if(!Adelante.isEmpty()){
        return Adelante.pop();
        }
        return null;
    }
    
    public String Retroceder(){
    if(!Atras.isEmpty()){
        return Atras.pop();
        }
        return null;
    }
    
    public void LimpiarAdelante (){
    Adelante.clear();
    }
    
    public boolean HayAdelante(){
    return !Adelante.isEmpty();
    }
    
    public boolean HayAtras(){
    return !Atras.isEmpty();
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package teleferico;
import java.util.ArrayList;
/**
 *
 * @author AREA_PROGRAMACION
 */
public class Linea {
    private String color;
    private ArrayList<Persona> filaPersonas;
    private ArrayList<Cabina> cabinas;
    private int cantidadCabinas;
    
    public Linea(String c){
        this.color = c;
        this.filaPersonas = new ArrayList<Persona>();
        this.cabinas = new ArrayList<Cabina>();
    }
    
    public void agregarPersona(Persona p){
        this.filaPersonas.add(p);
    }
    
    public void agregarCabina(Cabina c){
        this.cabinas.add(c);
    }
    
    
}

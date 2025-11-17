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
public class Cabina {
    private int nroCabina;
    private ArrayList<Persona> personasAbordo;
    
    public Cabina(int n){
        this.nroCabina = n;
        this.personasAbordo = new ArrayList<Persona>();
    }
    public void agregarPersona(Persona p){
        this.personasAbordo.add(p);
    }
}

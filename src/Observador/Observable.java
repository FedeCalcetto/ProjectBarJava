/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observador;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Observable {
    private ArrayList<ObservadorInterface> observadores = new ArrayList();
    
    public void agregarObservador(ObservadorInterface obs){
        if(!observadores.contains(obs)){
            observadores.add(obs);
        }
    }
    public void quitarObservador(ObservadorInterface obs){
        observadores.remove(obs);
    }
    public void avisar(Object evento){
        ArrayList<ObservadorInterface> copia = new ArrayList(observadores);
        for(ObservadorInterface obs:copia){
            obs.actualizar(evento, this);
        }
    }
}

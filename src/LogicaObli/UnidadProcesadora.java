/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaObli;

import Observador.Observable;
import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class UnidadProcesadora extends Observable{
    private String nombre;
    private ArrayList<Pedido> pedidos = new ArrayList();
    public enum eventos{cambioLista};
    
    
    public UnidadProcesadora(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }
    
    public void agregarPedido(Pedido p){
        pedidos.add(p);
        avisar(eventos.cambioLista);
    }
    
    public void eliminarPedido(Pedido p){
        pedidos.remove(p);
        avisar(eventos.cambioLista);
    }
}

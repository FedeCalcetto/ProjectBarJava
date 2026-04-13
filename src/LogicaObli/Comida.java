/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaObli;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Comida {
    
    private String nombre;
    private int precio;
    private UnidadProcesadora unidad;
    private ArrayList<Ingrediente> ingredientes = new ArrayList();
    private Categoria categoria;

    public Comida(String nombre, int precio, UnidadProcesadora unidad,Categoria categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.unidad = unidad;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public UnidadProcesadora getUnidad() {
        return unidad;
    }

    public ArrayList<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return nombre + " - " + precio ;
    }
    
    public void reintegrarStockComida(){  
        for(Ingrediente i: ingredientes){
            i.getInsumo().ReintegrarStock(i.getCantidad());
        }   
    }
    
    public boolean hayStockDisponible() {
    for (Ingrediente i : ingredientes) {
        if (!i.getInsumo().HayStock()) {
            return false;
        }
    }
        return true;
    }

    public void descontarStock() {
        for (Ingrediente i : ingredientes) {
            i.getInsumo().DescontarStock(i.getCantidad());
        }
    }
    
    
}

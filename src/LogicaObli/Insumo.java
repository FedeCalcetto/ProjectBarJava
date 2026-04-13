/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaObli;

/**
 *
 * @author Usuario
 */
public class Insumo {
    
    private String nombre;
    private int stockMinimo;
    private int stockActual;

    public Insumo(String nombre, int stockMinimo, int stockActual) {
        this.nombre = nombre;
        this.stockMinimo = stockMinimo;
        this.stockActual = stockActual;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }
    
    public boolean HayStock(){
        return this.stockActual >= this.stockMinimo;
    }
    public void DescontarStock(int cantidad){
        this.stockActual = this.stockActual - cantidad;
    }
    
    public void ReintegrarStock(int cantidad) {
        this.stockActual = this.stockActual + cantidad;
    }
}

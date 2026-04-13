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
public class Gestor extends Observable{
    
    private String nombreCompleto;
    private String usuario;
    private String contra;
    private UnidadProcesadora unidad;
    private boolean logueado;
    ArrayList<Pedido> pedidos = new ArrayList();
    public enum eventos{cambioTablaPedidos,listaPedidos};

    public Gestor(String nombreCompleto, String usuario, String contra, UnidadProcesadora unidad,boolean logueado) {
        this.nombreCompleto = nombreCompleto;
        this.usuario = usuario;
        this.contra = contra;
        this.unidad = unidad;
        this.logueado =logueado;
    }
    
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContra() {
        return contra;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public UnidadProcesadora getUnidad() {
        return unidad;
    }

    public void setLogueado(boolean logueado) {
        this.logueado = logueado;
    }
    
    
    public boolean Credenciales(String usuario,String contra){
        return usuario.equals(this.usuario) && contra.equals(this.contra);
    }
    
    public boolean EstaLogueado(){
        return this.logueado == true;
    }
    
    public void agregarPedido(Pedido p) throws RestauranteException{
        
        if(p ==null){
            throw new RestauranteException("Debe seleccionar un pedido");
        }
        this.unidad.eliminarPedido(p);
        p.setGestor(this);
        p.GestorTomoPedido(p);
        pedidos.add(p);
        avisar(eventos.cambioTablaPedidos);
        avisar(eventos.listaPedidos);
    }
    
    public void finalizarPedido(Pedido p) throws RestauranteException{
        
        if(p ==null){
            throw new RestauranteException("Debe seleccionar un pedido");
        }
        
        if(p.getEstado() == "Finalizado"){
            throw new RestauranteException("el pedido ya esta finalizado");
        }
        if(p.getEstado() == "Entregado"){
            throw new RestauranteException("el pedido ya fue entregado");
        }
        p.setEstado("Finalizado");
        avisar(eventos.cambioTablaPedidos);
    }
    
    public void entregarPedido(Pedido p) throws RestauranteException{
        
        if(p ==null){
            throw new RestauranteException("Debe seleccionar un pedido");
        }
        
        if(p.getEstado() == "Entregado"){
            throw new RestauranteException("el pedido ya fue entregado");
        }
        
        if(p.getEstado() != "Finalizado"){
            throw new RestauranteException("debe finalizar el pedido");
        }
        
        p.setEstado("Entregado");
        avisar(eventos.cambioTablaPedidos);
    }
    
    public boolean tienePedidos(){
        
        for(Pedido p: pedidos){
            if(p.getEstado() != "Entregado"){
                return true;
            }
        }
        return false;
    }
    
    public void salir() throws RestauranteException{
        
        if(tienePedidos()){
            throw new RestauranteException("Tiene pedidos pendientes");
        }
        this.setLogueado(false);
    }
}

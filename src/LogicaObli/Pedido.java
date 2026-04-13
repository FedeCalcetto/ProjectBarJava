/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaObli;

import java.util.Date;

/**
 *
 * @author Usuario
 */
public class Pedido {
    private Gestor gestor;
    private Date fecha;
    private Comida comida;
    private UnidadProcesadora unidad;
    private String estado;
    private String comentario;
    private Servicio servicio;
    
    public Pedido(Comida comida, String comentario,Servicio servicio) {
        this.comida = comida;
        this.comentario = comentario;
        this.servicio = servicio;
        this.fecha = new Date();
        this.estado = "Sin Confirmar";
    }

    public String getEstado() {
        return estado;
    }

    public String getComentario() {
        return comentario;
    }

    public void setGestor(Gestor gestor) {
        this.gestor = gestor;
    }

    public void setUnidad(UnidadProcesadora unidad) {
        this.unidad = unidad;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    
    
    public Gestor getGestor() {
        return gestor;
    }

    public Date getFecha() {
        return fecha;
    }

    public Comida getComida() {
        return comida;
    }

    public UnidadProcesadora getUnidad() {
        return unidad;
    }

    public void cambioEstado(String estado){
        this.setEstado(estado);
    }
    
    @Override
    public String toString() {
        return this.comida.getNombre() + " - " + this.servicio.getCliente().getNombreCompleto() + " - " + this.getFecha();
    }
    
    public void GestorTomoPedido(Pedido p){
        
        
        p.setEstado("Procesando");
        p.getServicio().avisarCambio();
    }

    public boolean SePuedeEliminar()throws RestauranteException{
        
        boolean sePuede = true;
        
        
        
        
        if(this.estado == "Procesando" || this.estado == "Finalizado"||this.estado == "Entregado"){
            sePuede = false;
            throw new RestauranteException("Un poco tarde…Ya estamos elaborando este pedido!");
        }
        
        return sePuede;
    }
  
}

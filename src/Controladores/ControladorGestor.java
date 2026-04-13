/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import LogicaObli.Gestor;
import LogicaObli.Pedido;
import LogicaObli.RestauranteException;
import LogicaObli.Servicio;
import LogicaObli.UnidadProcesadora;
import Observador.Observable;
import Observador.ObservadorInterface;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Usuario
 */
public class ControladorGestor implements ObservadorInterface{

    private InterfaceMenuGestor menuGestor;
    private Gestor gestor;
    private UnidadProcesadora unidad;
    //private Pedido pedido;

    public ControladorGestor(InterfaceMenuGestor menuGestor, Gestor gestor) {
        this.menuGestor = menuGestor;
        this.gestor = gestor;
        unidad = gestor.getUnidad();
        gestor.agregarObservador(this);
        unidad.agregarObservador(this);
        inicializarVista();
    }
    
    private void inicializarVista() {
        mostrarDatos();
        menuGestor.mostrarPedidosUnidad(this.gestor.getUnidad().getPedidos());
        menuGestor.mostrarPedidosGestor(this.gestor.getPedidos());
    }
    
    private void mostrarDatos(){
        menuGestor.mostrarDatos(this.gestor.getNombreCompleto() + " - " + this.gestor.getUnidad().getNombre());
    }
    
    public void agregarPedido(int pos){
        
        if(pos<0){
          menuGestor.mostrarError("Seleccione un pedido");
        }else{
            Pedido Seleccionado = gestor.getUnidad().getPedidos().get(pos);
        
        
            try {
                this.gestor.agregarPedido(Seleccionado);
            } catch (RestauranteException ex) {
                menuGestor.mostrarError(ex.getMessage());
            }   
        }
         
    }
    
    public void FinalizarPedido(int pos){
        
        if(pos<0){
            menuGestor.mostrarError("Seleccione un pedido");
        }else{
            Pedido Seleccionado = gestor.getPedidos().get(pos);
        
            try {
                this.gestor.finalizarPedido(Seleccionado);
                Seleccionado.getServicio().avisarCambio();
            } catch (RestauranteException ex) {
                menuGestor.mostrarError(ex.getMessage());
            }
        }
        
        
        
    }
    public void entregarPedido(int pos){
        
        if(pos<0){
            menuGestor.mostrarError("Seleccione un pedido");
        }else{
            Pedido Seleccionado = gestor.getPedidos().get(pos);

            try {
                this.gestor.entregarPedido(Seleccionado);
                Seleccionado.getServicio().avisarCambio();
            } catch (RestauranteException ex) {
                menuGestor.mostrarError(ex.getMessage());
            }
        }
        
        
    }
    
    public void salir(){
        try {
            this.gestor.salir();
            menuGestor.salir();
            gestor.quitarObservador(this);
        } catch (RestauranteException ex) {
            menuGestor.mostrarError(ex.getMessage());
        }
    }
    
    @Override
    public void actualizar(Object evento, Observable origen) {
        if(evento.equals(Gestor.eventos.cambioTablaPedidos)){
           menuGestor.mostrarPedidosGestor(this.gestor.getPedidos());
       }else if(evento.equals(Gestor.eventos.listaPedidos)){
           menuGestor.mostrarPedidosUnidad(this.gestor.getUnidad().getPedidos());
       }else if(evento.equals(UnidadProcesadora.eventos.cambioLista)){
           menuGestor.mostrarPedidosUnidad(this.gestor.getUnidad().getPedidos());
       }    
    }
    
}

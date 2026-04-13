/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import LogicaObli.Categoria;
import LogicaObli.Comida;
import LogicaObli.Dispositivo;
import LogicaObli.FachadaObli;
import LogicaObli.Pedido;
import LogicaObli.RestauranteException;
import LogicaObli.Servicio;
import Observador.Observable;
import Observador.ObservadorInterface;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Usuario
 */
public class ControladorCliente implements ObservadorInterface{

    public InterfaceMenuCliente menuCliente;
    public FachadaObli fachada;
    public Servicio servicio;
    //public Pedido pedido;
    
    public ControladorCliente(InterfaceMenuCliente menuCliente) {
        this.menuCliente = menuCliente;
        this.fachada = FachadaObli.getInstancia();
        //servicio.agregarObservador(this);
    }
    public void inicializarMenu(){
        menuCliente.Inicializar();
    }
    public void loginCliente(String numero, String contra){
        Servicio s;
        
        if(this.servicio == null){
            try {
            s = fachada.LoginCliente(numero, contra);
            this.servicio = s;
            servicio.agregarObservador(this);
            inicializarMenu();
            } catch (RestauranteException ex) {
                menuCliente.mostrarError(ex.getMessage());
            }
        }else{
            menuCliente.desInicializar();
            menuCliente.mostrarError("debe finalizar el servicio");
        }
        
        
        
    }
    
    public void cargarComidas(){
        menuCliente.listaComidas();
    }
    
    
    
    public int obtenerTotalPedidos() {
        return servicio.totalPedidos(); 
    }
    
    
    
    public void agregarPedido( String comentario,int pos1,int pos2)   {
        
        if(this.servicio !=null){
            
            if(pos1 >-1 && pos2 >-1 ){
                Categoria categoria = this.fachada.getCategorias().get(pos1);
                Comida comida = this.fachada.ComidasConStock(categoria).get(pos2);
                
                try {
                    servicio.agregarPedido(comida, comentario);
                } catch (RestauranteException ex) {
                    menuCliente.mostrarError(ex.getMessage());
                }
            }else{
                menuCliente.mostrarError("selecciones un pedido");
            }
            
            
            
        }else{
            menuCliente.mostrarError("debe identificarse");
        }
        
        
    }

    public void eliminarPedido(int pos)  {
        
        if(this.servicio !=null ){
            if(pos >-1){
                Pedido p = this.servicio.getPedidos().get(pos);
                
                try {
                    servicio.eliminarPedido(p);
                } catch (RestauranteException ex) {
                    menuCliente.mostrarError(ex.getMessage());
                }
                
            }else{
                menuCliente.mostrarError("debe seleccionar un pedido");
            }
            
        }else{
            menuCliente.mostrarError("debe identificarse");
        }
        
        
    }
    
    
    public void confirmarServicio(){
        
        if(this.servicio !=null){
            try {
                servicio.confirmarPedidos();
                fachada.actualizarTablas(this.servicio);
            } catch (RestauranteException ex) {
                menuCliente.mostrarError(ex.getMessage());
            }
        }else{
            menuCliente.mostrarError("debe identificarse");
        }
        
    }

    public void finalizarServicio(){
        
        if(this.servicio !=null){
            
            if(!this.servicio.noTienePedidos()){
                Double montoFinal = servicio.getCliente().getTipo().cobrarServicio(this.servicio.getPedidos());
                int montoTotal = servicio.totalPedidosServicio();
                int contador = servicio.cantidadDePedidosFinalizados();
                Double descuento = montoTotal - montoFinal;
                if(servicio.tienePedidosSinConfirmar()){
                    menuCliente.mostrarMensaje("Tienes pedidos sin confirmar!");
                }
                if(servicio.tienePedidosProcesando()){
                    menuCliente.mostrarMensaje("¡Tienes" + contador +"pedidos en proceso, recuerda ir a retirarlos!");
                }
                try {
                    //Dispositivo dispositivo = this.fachada.ObtenerDispositivo(servicio.getCliente());
                    this.servicio.finalizar();
                    menuCliente.mostrarError("Beneficio " + servicio.getCliente().getTipo().getTipo() + " el total es de: " + montoFinal + 
                                                " el total del descuento es de: " + descuento);
                    //dispositivo.liberarDispositivo();
                    //this.servicio.getDispositivo().liberarDispositivo();
                    
                    salir();
            
                } catch (RestauranteException ex) {
                    menuCliente.mostrarError(ex.getMessage());
                }
            }else{
                this.servicio.getDispositivo().liberarDispositivo();
                //menuCliente.desInicializar();
                salir();
            }
            
        }else{
            menuCliente.mostrarError("debe identificarse");
        }
        
        
    }
    
    private void salir(){
        menuCliente.desInicializar();
        servicio.quitarObservador(this);
        this.servicio = null;
    }
    
    @Override
    public void actualizar(Object evento, Observable origen) {
        if(evento.equals(Servicio.eventos.cambioTabla)){
           mostrarTabla();
       }else if(evento.equals(Servicio.eventos.cambioComida)){
           menuCliente.listaComidas();
       }else if(evento.equals(Servicio.eventos.cambioMonto)){
           menuCliente.totalServicio();
       }else if(evento.equals(Servicio.eventos.cambioError)){
           mostrarMensaje();
       }
    }
    
    private void mostrarTabla(){
        menuCliente.tablaPedidos(this.servicio.getPedidos());
    }
    private void mostrarMensaje(){
        String mensaje = "Nos hemos quedado sin stock de:\n";
                for (Pedido p : this.servicio.getPedidos()) {
                    mensaje += " - " + p.getComida().getNombre() + "\n";
                }
        menuCliente.mostrarError(mensaje.trim());
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaObli;

import Observador.Observable;
import java.util.ArrayList;
import java.util.Objects;

/**
 *
 * @author Usuario
 */
public class Servicio extends Observable{
    
    private Cliente cliente;
    private Dispositivo dispositivo;
    private ArrayList<Pedido> pedidos = new ArrayList();
    public enum eventos{cambioTabla,cambioComida,cambioMonto,cambioError};

    public Servicio(Cliente cliente, Dispositivo dispositivo) {
        this.cliente = cliente;
        this.dispositivo = dispositivo;
    }

    public Dispositivo getDispositivo() {
        return dispositivo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }
    public boolean ExisteCliente(){
        return this.cliente != null;
    }
    public void YaIdentificado()throws RestauranteException{
        
        if(this.dispositivo.getCliente() != null){
            throw new RestauranteException("debe primero finalizar el servicio actual");
        }
        
   
    } 
    
    public void agregarPedido(Comida comida, String comentario)throws RestauranteException{
        
        if(comida == null){
            throw new RestauranteException("Debe seleccionar un ítem");
        }
        if(this.cliente == null){
            throw new RestauranteException("Debe identificarse primero");
        }
        Pedido pedido = new Pedido(comida,comentario,this);
        this.pedidos.add(pedido);
        avisar(eventos.cambioTabla);
        avisar(eventos.cambioMonto);
        
    }
    
    public void eliminarPedido(Pedido p) throws RestauranteException{
        
        if(this.cliente == null){
            throw new RestauranteException("Debe identificarse antes de eliminar pedidos");
        }
        
        
        if(p == null){
            throw new RestauranteException("Debe seleccionar un pedido");
        }
        
        if(p.SePuedeEliminar()){
            
            if(p.getEstado() == "Confirmado"){
                p.getComida().reintegrarStockComida();
                p.getUnidad().eliminarPedido(p);
            }
            
            this.pedidos.remove(p);
            avisar(eventos.cambioTabla);
            avisar(eventos.cambioMonto);
            avisar(eventos.cambioComida);
        }

    }
    
    
    public void avisarCambio(){
        avisar(eventos.cambioTabla);

    }
    
    public void avisarMensaje(){
        avisar(eventos.cambioError);
    }
    
    public int totalPedidos(){
        int total = 0;
        
        for(Pedido p: pedidos){
            
                total = total + p.getComida().getPrecio();
        }
        
        return total;
    }
    
    public int totalPedidosServicio(){
        int total = 0;
        
        for(Pedido p: pedidos){
            
            if(!p.getEstado().equals("Sin Confirmar")){
                total = total + p.getComida().getPrecio();
            }
        }
        
        return total;
    }
    
    public void confirmarPedidos()throws RestauranteException{
        int contador = 0;
        ArrayList<Pedido> pedidosSinStock = new ArrayList<>();

        if(this.cliente == null){
            throw new RestauranteException("Debe identificarse antes de confirmar pedidos");
        }
        
        
    for (Pedido p : pedidos) {
        if (p.getEstado().equals("Sin Confirmar")) {
            //boolean tieneStock = true;

            if (!p.getComida().hayStockDisponible()) {
                pedidosSinStock.add(p);
                continue;
            }

            p.getComida().descontarStock();

            p.setEstado("Confirmado");
            p.setUnidad(p.getComida().getUnidad());
            p.getUnidad().agregarPedido(p);
            contador++;
        }
    }

            // Eliminar todos los pedidos sin stock al final
            pedidos.removeAll(pedidosSinStock);

            // Avisar una sola vez después de todos los cambios
            avisar(eventos.cambioComida);
            avisar(eventos.cambioTabla);
            avisar(eventos.cambioMonto);

            if (contador <= 0 && pedidosSinStock.isEmpty()) {
                throw new RestauranteException("No hay pedidos nuevos");
            }

            if (!pedidosSinStock.isEmpty()) {

                String mensaje = "Nos hemos quedado sin stock de:\n";
                for (Pedido p : pedidosSinStock) {
                    mensaje += " - " + p.getComida().getNombre() + "\n";
                }
                throw new RestauranteException(mensaje.trim());
            }
    }
    
    public boolean noTienePedidos(){
        return pedidos.size()<=0;
    }
    
    public void finalizar() throws RestauranteException{
        
        if(this.cliente == null){
            throw new RestauranteException("debe identificarse");
        }
        if(pedidos.size()<=0){
            throw new RestauranteException("no hay pedidos");
        }
        
        this.dispositivo.liberarDispositivo();
    }
    
    public boolean tienePedidosSinConfirmar(){
        
        for(Pedido p:pedidos){
            if(p.getEstado().equals("Sin Confirmar")){
                return true;
            }
        }
        return false;
    }
    
    public boolean tienePedidosProcesando(){
        
        for(Pedido p:pedidos){
            if(p.getEstado() == "Procesando"){
                return true;
            }
        }
        return false;
    }
    
    public int cantidadDePedidosFinalizados(){
        int contador = 0;
        
        for(Pedido p: pedidos){
            if(p.getEstado() == "Finalizado"){
                contador ++;
            }
        }
        return contador;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Servicio other = (Servicio) obj;
        if (!Objects.equals(this.cliente, other.cliente)) {
            return false;
        }
        return Objects.equals(this.dispositivo, other.dispositivo);
    }
    
}

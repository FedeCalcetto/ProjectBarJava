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
public class SistemaAcceso {
    
    private ArrayList<Cliente> clientes = new ArrayList();
    private ArrayList<Gestor> gestores = new ArrayList();
    private ArrayList<Dispositivo> dispositivos = new ArrayList();
    private ArrayList<Servicio> servicios = new ArrayList();
    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Gestor> getGestores() {
        return gestores;
    }

    public ArrayList<Dispositivo> getDispositivos() {
        return dispositivos;
    }

    public ArrayList<Servicio> getServicios() {
        return servicios;
    }
    
    
    
    public void agregarCliente(String nombreCompleto, String numero, String password,TipoCliente tipo){
        Cliente cliente = new Cliente(nombreCompleto, numero, password,tipo);
        clientes.add(cliente);
    }
    
    public void agregarGestor(String nombreCompleto, String nombre, String password,UnidadProcesadora unidad,boolean logueado){
        Gestor gestor = new Gestor(nombreCompleto, nombre, password,unidad,logueado);
        gestores.add(gestor);
    }
    
    public void agregarDispositivo(int id){
        Dispositivo dispositivo = new Dispositivo(id);
        dispositivos.add(dispositivo);
    }
    
    public Servicio LoginCliente(String numero, String contra) throws RestauranteException {
    for (Cliente cliente : clientes) {
        if (cliente.CredencialesCliente(numero, contra)) {
            if (LogueadoEnOtroDispositivo(cliente)) {
                throw new RestauranteException("Ud. ya está identificado en otro dispositivo");
            }

            Dispositivo d = generarDispositivo();
            
            d.setCliente(cliente);
            Servicio s = new Servicio(cliente, d);
            servicios.add(s);
            return s;
        }
    }

    throw new RestauranteException("Credenciales incorrectas.");
}

    
    public Gestor LoginGestor(String usuario, String contra)throws RestauranteException{
        
        for (Gestor g : gestores) {
        if (g.Credenciales(usuario, contra)) {
            if (g.EstaLogueado()) {
                throw new RestauranteException("Acceso denegado. El usuario ya está logueado.");
            }
            
             g.setLogueado(true);
            return g;
        }
    }
    throw new RestauranteException("Credenciales incorrectas.");
    }
    
    private boolean LogueadoEnOtroDispositivo(Cliente c){
        for (Dispositivo d : dispositivos) {
        Cliente asignado = d.getCliente();
        if (asignado != null && asignado.equals(c)) {
            return true;
        }
    }
        return false;
    }
    private Dispositivo generarDispositivo(){
        
        Dispositivo dispositivo = null;
        
        for(Dispositivo d: dispositivos){
            if(d.getCliente() == null){
                dispositivo = d;
                return dispositivo;
            }
        }
        return dispositivo;
    }
    
    public Dispositivo ObtenerDispositivo(Cliente cliente) throws RestauranteException{
        Dispositivo dispositivo = null;
        
        if(cliente == null){
            throw new RestauranteException("debe identificarse");
        }
        
        for(Dispositivo d: dispositivos){
            if(d.getCliente().equals(cliente)){
                dispositivo = d;
                return dispositivo;
            }
        }
        return dispositivo;
    }
    
    public void actualizarTablas(Servicio servicio) throws RestauranteException {
        for (Servicio s : servicios) {
            ArrayList<Pedido> pedidosAEliminar = new ArrayList<>();
            
            if(!s.equals(servicio)){
                for (Pedido p : s.getPedidos()) {
                    if (!p.getComida().hayStockDisponible()) {
                        pedidosAEliminar.add(p);
                    }
                }

                for (Pedido p : pedidosAEliminar) {
                    s.avisarMensaje();
                    s.eliminarPedido(p);
                    s.avisarCambio();
                }
            }
            
            
        }  
    }
    
}

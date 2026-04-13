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
public class FachadaObli {
    
    private SistemaAcceso sAcceso = new SistemaAcceso();
     private SistemaMenu sMenu = new SistemaMenu();
    
    private static FachadaObli instancia = new FachadaObli();

    public static FachadaObli getInstancia() {
        return instancia;
    }
    
    private FachadaObli() {
    }

    public void agregarCliente(String nombreCompleto, String numero, String password,TipoCliente tipo) {
        sAcceso.agregarCliente(nombreCompleto, numero, password,tipo);
    }

    public void agregarGestor(String nombreCompleto, String nombre, String password, UnidadProcesadora unidad,boolean logueado) {
        sAcceso.agregarGestor(nombreCompleto, nombre, password, unidad,logueado);
    }

    public void agregarDispositivo(int id) {
        sAcceso.agregarDispositivo(id);
    }

    public ArrayList<Cliente> getClientes() {
        return sAcceso.getClientes();
    }

    public ArrayList<Gestor> getGestores() {
        return sAcceso.getGestores();
    }

    public ArrayList<Dispositivo> getDispositivos() {
        return sAcceso.getDispositivos();
    }

    public ArrayList<Categoria> getCategorias() {
        return sMenu.getCategorias();
    }

    public ArrayList<Comida> getComidas() {
        return sMenu.getComidas();
    }

    public Categoria agregarCategoria(String nombre) {
        return sMenu.agregarCategoria(nombre);
    }

    public Comida agregarComida(String nombre, int precio, UnidadProcesadora unidad, Categoria categoria) {
        return sMenu.agregarComida(nombre, precio, unidad, categoria);
    }

    public Gestor LoginGestor(String usuario, String contra) throws RestauranteException {
        return sAcceso.LoginGestor(usuario, contra);
    }

    public Servicio LoginCliente(String numero, String contra) throws RestauranteException {
        return sAcceso.LoginCliente(numero, contra);
    }

    public ArrayList<Comida> ComidasConStock(Categoria categoria) {
        return sMenu.ComidasConStock(categoria);
    }

    public Dispositivo ObtenerDispositivo(Cliente cliente) throws RestauranteException {
        return sAcceso.ObtenerDispositivo(cliente);
    }

    public void actualizarTablas(Servicio s) throws RestauranteException {
        sAcceso.actualizarTablas(s);
    }
    
    
}

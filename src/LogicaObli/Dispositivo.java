/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaObli;

/**
 *
 * @author Usuario
 */
public class Dispositivo {
    private int id;
    private Cliente cliente;


    public Dispositivo(int id,Cliente cliente) {
        this.id = id;
        this.cliente = cliente;

    }

    public Dispositivo(int id) {
        this.id = id;
        this.cliente = cliente;

    }
    
    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public void verificarClienteActual() throws RestauranteException {
        if (this.getCliente() !=null) {
            throw new RestauranteException("Debe primero finalizar el servicio actual");
        }
    }
    
    public void liberarDispositivo(){
        setCliente(null);
    }
}

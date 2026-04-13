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
public abstract class TipoCliente {
    private String tipo;

    public TipoCliente(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
    
    
    public abstract double cobrarServicio(ArrayList<Pedido> pedidos);
}

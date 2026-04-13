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
public class ClienteFrecuente extends TipoCliente{

    public ClienteFrecuente(String tipo) {
        super(tipo);
    }


    @Override
    public double cobrarServicio(ArrayList<Pedido> pedidos) {
        int total = 0;
        
        for(Pedido p: pedidos){
            if(!p.getComida().getCategoria().getNombre().equals("Cafes") && !p.getEstado().equals("Sin Confirmar")){
                total = total+ p.getComida().getPrecio();
            }
        }
        
        return total;
    }


    
}

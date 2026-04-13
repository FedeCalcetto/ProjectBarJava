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
public class ClientePreferencial extends TipoCliente{
    
    public ClientePreferencial(String tipo) {
        super(tipo);
    }



    @Override
    public double cobrarServicio(ArrayList<Pedido> pedidos) {
        double total = 0;
        
        for(Pedido p: pedidos){
            if(!p.getComida().getNombre().equals("agua mineral") && !p.getEstado().equals("Sin Confirmar")){
                total = total + p.getComida().getPrecio();
            }
           
        }
        
        if(total>=2000){
            total = total * 0.95;
        }
        
        return total;
    }
    
}

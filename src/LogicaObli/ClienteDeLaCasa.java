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
public class ClienteDeLaCasa extends TipoCliente{
    
    public ClienteDeLaCasa(String tipo) {
        super(tipo);
    }



    @Override
    public double cobrarServicio(ArrayList<Pedido> pedidos) {
        int total = 0;
        
        for(Pedido p: pedidos){
            
           if(!p.getEstado().equals("Sin Confirmar")){
                total = total + p.getComida().getPrecio();
            }
        }
        
        total = total - 500;
        
        if(total<0){
            total = 0;
        }
        
        return total;
    }
    
}

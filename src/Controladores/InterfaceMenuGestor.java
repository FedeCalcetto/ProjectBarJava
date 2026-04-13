/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controladores;

import LogicaObli.Pedido;
import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public interface InterfaceMenuGestor {

    public void mostrarDatos(String datos);

    public void mostrarPedidosUnidad(ArrayList<Pedido> pedidos);

    public void mostrarPedidosGestor(ArrayList<Pedido> pedidos);

    public void mostrarError(String message);
    
    public void salir();
    
}

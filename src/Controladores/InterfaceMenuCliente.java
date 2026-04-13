/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controladores;

import LogicaObli.Categoria;
import LogicaObli.Comida;
import LogicaObli.Pedido;
import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public interface InterfaceMenuCliente {

    public void Inicializar();

    public void mostrarError(String message);
    
    public void mostrarMensaje(String message);
    
    public void listaComidas();
    
    public void tablaPedidos(ArrayList<Pedido> pedidos);
    
    public void totalServicio();
    
    public void desInicializar();
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inicioObli;

import LogicaObli.Categoria;
import LogicaObli.Cliente;
import LogicaObli.ClienteDeLaCasa;
import LogicaObli.ClienteFrecuente;
import LogicaObli.ClientePreferencial;
import LogicaObli.Comida;
import LogicaObli.Dispositivo;
import LogicaObli.FachadaObli;
import LogicaObli.Ingrediente;
import LogicaObli.Insumo;
import LogicaObli.TipoCliente;
import LogicaObli.UnidadProcesadora;

/**
 *
 * @author Usuario
 */
public class DatosDePruebaObli {
    public static void cargar(){
        FachadaObli fachada = FachadaObli.getInstancia();
    
        //unidades procesadoras
        UnidadProcesadora cocina = new UnidadProcesadora("cocina");
        UnidadProcesadora bar = new UnidadProcesadora("bar");
        TipoCliente frecuencial = new ClienteFrecuente("Frecuencial");
        Cliente c = new Cliente("prueba","3","c",frecuencial);
        fachada.getClientes().add(c);
        Dispositivo dispositivo = new Dispositivo(1,c);
        
        fachada.getDispositivos().add(dispositivo);
        //clientes
        TipoCliente preferencial = new ClientePreferencial("Preferencial");
        fachada.agregarCliente("Fede","1","a",preferencial);
        TipoCliente deLaCasa = new ClienteDeLaCasa("De la Casa");
        fachada.agregarCliente("Nico","2","b",deLaCasa);
        TipoCliente comun = new ClienteDeLaCasa("Comun");
        fachada.agregarCliente("Kate","3","c",comun);
        //TipoCliente frecuente = new ClienteDeLaCasa("Frecuente");
        fachada.agregarCliente("Adam","4","b",frecuencial);
        
        //gestores
        fachada.agregarGestor("Michael", "Michael", "1", bar,false);
        fachada.agregarGestor("SpringTrap", "SpringTrap", "3", bar,false);
        fachada.agregarGestor("Cenobita", "Cenobita", "2", cocina,false);
        fachada.agregarGestor("GhostFace", "GhostFace", "4", cocina,false);
        //dispositivos
        fachada.agregarDispositivo(1);
        fachada.agregarDispositivo(2);
        fachada.agregarDispositivo(3);
        fachada.agregarDispositivo(4);
        
        //insumos
        Insumo aceituna = new Insumo("Aceituna", 10, 50);
        Insumo carne = new Insumo("Carne", 20, 80);
        Insumo queso = new Insumo("Queso", 15, 30);
        Insumo tomate = new Insumo("Tomate", 12, 25);
        Insumo harina = new Insumo("Harina", 30, 100);
        Insumo cebolla = new Insumo("Cebolla", 10, 40);
        Insumo vino = new Insumo("Vino Tinto", 5, 10);
        Insumo sprite = new Insumo("sprite", 8, 20);
        Insumo chocolate = new Insumo("Chocolate", 6, 15);
        Insumo azucar = new Insumo("Azucar", 10, 11);
        Insumo cafesito = new Insumo("cafe", 10, 11);
        
        //ingredientes
        Ingrediente ingrediente1 = new Ingrediente(aceituna, 5);  
        Ingrediente ingrediente2 = new Ingrediente(carne, 3);    
        Ingrediente ingrediente3 = new Ingrediente(queso, 2);    
        Ingrediente ingrediente4 = new Ingrediente(tomate, 4);   
        Ingrediente ingrediente5 = new Ingrediente(harina, 10);  
        Ingrediente ingrediente6 = new Ingrediente(cebolla, 6);  
        Ingrediente ingrediente7 = new Ingrediente(vino, 1);    
        Ingrediente ingrediente8 = new Ingrediente(sprite, 3);  
        Ingrediente ingrediente9 = new Ingrediente(chocolate, 5);
        Ingrediente ingrediente10 = new Ingrediente(azucar, 7);
        Ingrediente ingrediente11 = new Ingrediente(cafesito, 7);
        
        //categorias
        Categoria vinos = fachada.agregarCategoria("Vinos");
        Categoria entrada = fachada.agregarCategoria("Entradas");
        Categoria plato = fachada.agregarCategoria("Platos principales");
        Categoria postre = fachada.agregarCategoria("Postres");
        Categoria bebida = fachada.agregarCategoria("Bebidas");
        Categoria cafe = fachada.agregarCategoria("Cafes");
    
        //comidas
        Comida comida1 = fachada.agregarComida("Mousse de Chocolate", 150, cocina, postre);
        comida1.getIngredientes().add(ingrediente9);
        comida1.getIngredientes().add(ingrediente10);
        comida1.getIngredientes().add(ingrediente5);
        Comida comida2 = fachada.agregarComida("Brownie de chocolate", 240, cocina, postre);
        comida2.getIngredientes().add(ingrediente9);
        comida2.getIngredientes().add(ingrediente10);
        comida2.getIngredientes().add(ingrediente5);
        Comida comida3 = fachada.agregarComida("Coctel de Vino Tinto", 90, bar, bebida);
        comida3.getIngredientes().add(ingrediente7);
        comida3.getIngredientes().add(ingrediente8);
        Comida comida4 = fachada.agregarComida("Coctel de Chocolate", 70, bar, bebida);
        comida4.getIngredientes().add(ingrediente8);
        comida4.getIngredientes().add(ingrediente7);
        Comida comida5 = fachada.agregarComida("cafe Mocha", 70, bar, cafe);
        comida5.getIngredientes().add(ingrediente11);
        comida5.getIngredientes().add(ingrediente10);
        Comida comida6 = fachada.agregarComida("cafe negro", 20, bar, cafe);
        comida6.getIngredientes().add(ingrediente10);
        comida6.getIngredientes().add(ingrediente11);
        Comida comida7 = fachada.agregarComida("Pizza de Carne y Queso", 2000, cocina, plato);
        comida7.getIngredientes().add(ingrediente1);
        comida7.getIngredientes().add(ingrediente2);
        comida7.getIngredientes().add(ingrediente3);
        comida7.getIngredientes().add(ingrediente4);
        comida7.getIngredientes().add(ingrediente5);
        Comida comida8 = fachada.agregarComida("Pasta a la Bolognesa", 220, cocina, plato);
        comida8.getIngredientes().add(ingrediente1);
        comida8.getIngredientes().add(ingrediente2);
        comida8.getIngredientes().add(ingrediente4);
        comida8.getIngredientes().add(ingrediente6);
        Comida comida9 = fachada.agregarComida("Ensalada de Tomate y Queso", 110, cocina, entrada);
        comida9.getIngredientes().add(ingrediente1);
        comida9.getIngredientes().add(ingrediente3);
        comida9.getIngredientes().add(ingrediente4);
        comida9.getIngredientes().add(ingrediente6);
        Comida comida10 = fachada.agregarComida("Croquetas de Carne", 100, cocina, entrada);
        comida10.getIngredientes().add(ingrediente6);
        comida10.getIngredientes().add(ingrediente1);
        comida10.getIngredientes().add(ingrediente2);
        comida10.getIngredientes().add(ingrediente4);
        Comida comida12 = fachada.agregarComida("Vino blanco", 150, bar, vinos);
        comida12.getIngredientes().add(ingrediente10);
        comida12.getIngredientes().add(ingrediente7);
        Comida comida11 = fachada.agregarComida("Vino Malbec", 170, bar, vinos);
        comida11.getIngredientes().add(ingrediente10);
        comida11.getIngredientes().add(ingrediente7);
        Comida comida13 = fachada.agregarComida("agua mineral", 20, bar, bebida);
        comida13.getIngredientes().add(ingrediente8);
        
        
        vinos.getComidas().add(comida11);
        vinos.getComidas().add(comida12);
        entrada.getComidas().add(comida9);
        entrada.getComidas().add(comida10);
        plato.getComidas().add(comida8);
        plato.getComidas().add(comida7);
        cafe.getComidas().add(comida6);
        cafe.getComidas().add(comida5);
        bebida.getComidas().add(comida4);
        bebida.getComidas().add(comida3);
        bebida.getComidas().add(comida13);
        postre.getComidas().add(comida2);
        postre.getComidas().add(comida1);
    }
    
    public static void test(){
        FachadaObli fachada = FachadaObli.getInstancia();
        System.out.println(fachada.getCategorias());
        System.out.println(fachada.getComidas());
        
    }
}

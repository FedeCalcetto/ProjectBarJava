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
public class SistemaMenu {
    
    private ArrayList<Categoria> categorias = new ArrayList();
    private ArrayList<Comida> comidas = new ArrayList();

    public ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    public ArrayList<Comida> getComidas() {
        return comidas;
    }
    
    public Categoria agregarCategoria(String nombre){
        Categoria categoria = new Categoria(nombre);
        categorias.add(categoria);
        return categoria;
    }
    
    public Comida agregarComida(String nombre, int precio, UnidadProcesadora unidad,Categoria categoria){
        Comida comida = new Comida(nombre, precio, unidad,categoria);
        comidas.add(comida);
        return comida;
    }
    
    public ArrayList<Comida> ComidasConStock(Categoria categoria){
        ArrayList<Comida> retorno = new ArrayList<>();

    for (Comida c : comidas) {
        if (c.getCategoria().equals(categoria)) {
            boolean tieneStock = true;

            for (Ingrediente i : c.getIngredientes()) {
                if (!i.getInsumo().HayStock()) {
                    tieneStock = false;
                    break;
                }
            }

            if (tieneStock) {
                retorno.add(c);
            }
        }
    }

    return retorno;
    }
    
}

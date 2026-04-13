/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import LogicaObli.FachadaObli;
import LogicaObli.Gestor;
import LogicaObli.RestauranteException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Usuario
 */
public class ControladorLogin {
    
    public InterfaceLogin menuLogin;
    public FachadaObli fachada;
    public Gestor gestor;

    public ControladorLogin(InterfaceLogin menuLogin) {
        this.menuLogin = menuLogin;
        this.fachada = FachadaObli.getInstancia();
    }
    
    public void loginGestor(String usuario,String contra){
        try {
            Gestor gestor = fachada.LoginGestor(usuario, contra);
            this.gestor = gestor;
            menuLogin.iniciar();
            
        } catch (RestauranteException ex) {
            menuLogin.mostrarError(ex.getMessage());
        }
    }
    
    
}

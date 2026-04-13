/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaObli;

import java.util.Objects;

/**
 *
 * @author Usuario
 */
public class Cliente {
    private String nombreCompleto;
    private String numeroCliente;
    private String contra;
    private TipoCliente tipo;

    public Cliente(String nombreCompleto, String numeroCliente, String contra,TipoCliente tipo) {
        this.nombreCompleto = nombreCompleto;
        this.numeroCliente = numeroCliente;
        this.contra = contra;
        this.tipo = tipo;
    }

    public TipoCliente getTipo() {
        return tipo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getNumeroCliente() {
        return numeroCliente;
    }

    public String getContra() {
        return contra;
    }

    @Override
    public String toString() {
        return nombreCompleto;
    }
    
    public boolean CredencialesCliente(String numero, String contra){
        return numero.equals(this.numeroCliente) && contra.equals(this.contra);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Cliente other = (Cliente) obj;
        return Objects.equals(this.numeroCliente, other.numeroCliente);
    }
    
}

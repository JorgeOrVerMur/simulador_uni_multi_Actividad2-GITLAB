/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ufps.modelo;

/**
 *
 * @author madarme
 */
public class Proceso {
    //P0... Pn
    private int id_proceso;
    //RRIIRR...
    private String cadena_ejecucion;

    public Proceso() {
    }

    public Proceso(int id_proceso, String cadena_ejecucion) {
        this.id_proceso = id_proceso;
        this.cadena_ejecucion = cadena_ejecucion;
    }

    public int getId_proceso() {
        return id_proceso;
    }

    public void setId_proceso(int id_proceso) {
        this.id_proceso = id_proceso;
    }

    public String getCadena_ejecucion() {
        return cadena_ejecucion;
    }

    public void setCadena_ejecucion(String cadena_ejecucion) {
        this.cadena_ejecucion = cadena_ejecucion;
    }

    @Override
    public String toString() {
        return "Proceso{" + "id_proceso=" + id_proceso + ", cadena_ejecucion=" + cadena_ejecucion + '}'+"\n";
    }
    
    
}

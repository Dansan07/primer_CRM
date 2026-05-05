/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_herencia;

import java.util.Date;

/**
 *
 * @author Usuario
 */
public class Actor extends DatosGenerales{
    
    private String nacimiento;
    private double sueldo_acumulado;

    public Actor() {
    }

    public Actor(String nacimiento, double sueldo_acumulado, String nombre, String Cedula, String sexo) {
        super(nombre, Cedula, sexo);
        this.nacimiento = nacimiento;
        this.sueldo_acumulado = sueldo_acumulado;
    }   

    public String getNacimiento() {
        return nacimiento;
    }

    public void setNacimiento(String nacimiento) {
        this.nacimiento = nacimiento;
    }

    public double getSueldo_acumulado() {
        return sueldo_acumulado;
    }

    public void setSueldo_acumulado(double sueldo_acumulado) {
        this.sueldo_acumulado = sueldo_acumulado;
    }    
}

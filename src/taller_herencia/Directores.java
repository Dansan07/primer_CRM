/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_herencia;

/**
 *
 * @author Usuario
 */
public class Directores extends DatosGenerales{
        
    private int anios_experiencia;
    private String lugar_nacimiento;

    public Directores() {
    }

    public Directores(int anios_experiencia, String lugar_nacimiento, String nombre, String Cedula, String sexo) {
        super(nombre, Cedula, sexo);
        this.anios_experiencia = anios_experiencia;
        this.lugar_nacimiento = lugar_nacimiento;
    }

    public int getAnios_experiencia() {
        return anios_experiencia;
    }

    public void setAnios_experiencia(int anios_experiencia) {
        this.anios_experiencia = anios_experiencia;
    }

    public String getLugar_nacimiento() {
        return lugar_nacimiento;
    }

    public void setLugar_nacimiento(String lugar_nacimiento) {
        this.lugar_nacimiento = lugar_nacimiento;
    }    
}

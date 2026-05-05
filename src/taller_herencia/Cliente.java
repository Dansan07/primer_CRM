/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_herencia;

/**
 *
 * @author Usuario
 */
public class Cliente extends DatosGenerales{
    
    private String correo;   

    public Cliente() {
    }

    public Cliente(String correo, String nombre, String Cedula, String sexo, String telefono, String direccion) {
        super(nombre, Cedula, sexo, telefono, direccion);
        this.correo = correo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }    
}

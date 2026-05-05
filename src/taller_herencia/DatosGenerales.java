/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_herencia;

/**
 *
 * @author Usuario
 */
public class DatosGenerales {
    private String nombre;
    private String Cedula;
    private String sexo;    
    private String telefono;
    private String direccion;
    
    public DatosGenerales() {
    }

    public DatosGenerales(String nombre, String Cedula, String sexo, String telefono, String direccion) {
        this.nombre = nombre;
        this.Cedula = Cedula;
        this.sexo = sexo;
        this.telefono = telefono;
        this.direccion = direccion;
    }    

    public DatosGenerales(String nombre, String Cedula, String sexo) {
        this.nombre = nombre;
        this.Cedula = Cedula;
        this.sexo = sexo;
    }    

    public DatosGenerales(String telefono, String direccion) {
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public DatosGenerales(String nombre) {
        this.nombre = nombre;
    }    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    
}

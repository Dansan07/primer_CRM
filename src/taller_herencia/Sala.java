/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_herencia;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Sala extends DatosGenerales{
    
    private ArrayList<Pelicula> listPeliculas;

    public Sala() {
    }

    public Sala(ArrayList<Pelicula> listPeliculas, String telefono, String direccion) {
        super(telefono, direccion);
        this.listPeliculas = listPeliculas;
    }

    public ArrayList<Pelicula> getListPeliculas() {
        return listPeliculas;
    }

    public void setListPeliculas(ArrayList<Pelicula> listPeliculas) {
        this.listPeliculas = listPeliculas;
    }    
}

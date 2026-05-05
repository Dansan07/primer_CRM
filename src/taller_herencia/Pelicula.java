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
public class Pelicula extends DatosGenerales{
    
    private String codigo;
    private String genero;    
    private double duracion;
    private String director;
    private ArrayList<Actor> listActores;

    public Pelicula() {
    }

    public Pelicula(String codigo, String genero, double duracion, String director, ArrayList<Actor> listActores, String nombre) {
        super(nombre);
        this.codigo = codigo;
        this.genero = genero;
        this.duracion = duracion;
        this.director = director;
        this.listActores = listActores;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public ArrayList<Actor> getListActores() {
        return listActores;
    }

    public void setListActores(ArrayList<Actor> listActores) {
        this.listActores = listActores;
    }    
}

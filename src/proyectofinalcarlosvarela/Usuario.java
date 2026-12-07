/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinalcarlosvarela;

/**
 *
 * @author Msi GF63
 */
public class Usuario {
    private String nombre;
    private String contra;
    private String tipo;

    public Usuario(String nombre, String contra, String tipo) {
        this.nombre = nombre;
        this.contra = contra;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getContra() {
        return contra;
    }

    public String getTipo() {
        return tipo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setContra(String contra) {
        this.contra = contra;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
}

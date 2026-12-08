/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinalcarlosvarela;

import java.util.ArrayList;

/**
 *
 * @author Msi GF63
 */
public class CrearUsuarios {
    ArrayList<Usuario> usuarios = new ArrayList<>();
    
    public boolean agregarUsuario(Usuario nuevo) {

        for (Usuario usuario : usuarios) {

            if (usuario.getNombre().equals(nuevo.getNombre())) {
                return false;
            }

        }

        usuarios.add(nuevo);

        return true;
    }

    public Usuario buscarUsuario(String nombre, String password) {

        for (Usuario usuario : usuarios) {

            if (usuario.getNombre().equals(nombre) && usuario.getContra().equals(password)) {

                return usuario;

            }

        }

        return null;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

}



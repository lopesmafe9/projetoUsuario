/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author maria
 */
public class Main {
    public static void main(String[] args) {

        Usuario u = new Usuario("Maria", "maria@email.com");

        UsuarioDAO dao = new UsuarioDAO();
        dao.salvar(u);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author maria
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;

public class conexaoTest {

    //SUCESSO
    @Test
    public void testeConexaoSucesso() {
        try {
            Connection conn = Conexao.conectar();
            assertNotNull(conn);
        } catch (Exception e) {
            fail("Era pra conectar");
        }
    }

    //FALHA
    @Test
    public void testeConexaoFalha() {
        try {
            Connection conn = java.sql.DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db_usuario",
                "root",
                "senha_errada"
            );
            fail("Era pra falhar");
        } catch (Exception e) {
            assertTrue(true);
        }
    }
}
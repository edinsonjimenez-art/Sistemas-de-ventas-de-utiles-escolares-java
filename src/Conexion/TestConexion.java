
package Conexion;

import java.sql.SQLException;


public class TestConexion {
    
     public static void main(String [] args) throws SQLException{
        ConexionOracle conexion = new ConexionOracle();
        conexion. conectar();
    }
    
}

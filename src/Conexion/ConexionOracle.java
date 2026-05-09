
package Conexion;
import java.sql.*;
import javax.swing.JOptionPane;

public class ConexionOracle {
    
    private final String DRIVER = "oracle.jdbc.OracleDriver";
    private final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private final String USER = "EDU";
    private final String PASSWORD = "123456";
    
     
    public Connection cadena;
    
    public ConexionOracle(){
        this.cadena = null;
    }
    public Connection conectar() throws SQLException{
        try{
                Class.forName(DRIVER);
                this.cadena = DriverManager.getConnection(URL,USER,PASSWORD);
               // JOptionPane.showMessageDialog(null, "Conexion Exitosa a la Base de Datos");
                
            }catch(ClassNotFoundException | SQLException e){
                JOptionPane.showMessageDialog(null, "Error" + e.getMessage());
                System.exit(0);
            }
        return this.cadena;
    }
    
    public void desconectar(){
        try{
            this.cadena.close();
           // JOptionPane.showMessageDialog(null, "Conexion cerrada exitosamente");
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Error" + e.getMessage());
        }        
    }
    
    
    
}

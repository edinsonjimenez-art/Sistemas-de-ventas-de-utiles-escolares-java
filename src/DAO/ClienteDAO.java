
package DAO;

import Modelos.ModeloCliente;
import java.util.List;


public interface ClienteDAO {
    
     void agregarCliente(ModeloCliente cliente);
    ModeloCliente buscarPorId(int id);
    List<ModeloCliente> obtenerTodosLosClientes();
    void modificarCliente(ModeloCliente cliente);
    void eliminarCliente(int id);
  
}

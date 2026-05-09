
package DAO;


import Modelos.ModeloProducto;
import java.util.List;

public interface ProductoDAO {
    void agregarProducto(ModeloProducto producto);
    ModeloProducto buscarPorId(int id);
    List<ModeloProducto> obtenerTodosLosProductos();
    void modificarProducto(ModeloProducto producto);
    void eliminarProducto(int id);
    
}


package DAO;

import Modelos.ModeloVenta;
import java.util.List;


public interface VentaDAO {
    
   void agregarVenta(ModeloVenta venta);
    int obtenerUltimaFactura();
    void agregarDetalleVenta(int idFactura, int idProducto, int cantidad, double precioVenta);
    void actualizarStock(int idProducto, int cantidad);
    
}

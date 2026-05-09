
package Controlador;

import DAO.ProductoDAO;
import DAOImpl.ProductoDAOImpl;
import Modelos.ModeloProducto;
import Utils.EstiloTabla;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;



public class ControladorProducto {
    
    private ProductoDAO productoDAO;

    public ControladorProducto() {
        this.productoDAO = new ProductoDAOImpl();
    }

    public void MostrarProductos(JTable tablaTotalproductos) {
        List<ModeloProducto> productos = productoDAO.obtenerTodosLosProductos();
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("NombreProducto");
        modelo.addColumn("Precio");
        modelo.addColumn("Stock");

        for (ModeloProducto producto : productos) {
            modelo.addRow(new Object[]{
                producto.getIdProducto(),
                producto.getNombreProducto(),
                producto.getPrecioProducto(),
                producto.getStcokProducto()
            });
        }

        tablaTotalproductos.setModel(modelo);
        EstiloTabla.aplicarEstiloTablaproductos(tablaTotalproductos);
    }

    public void AgregarProducto(JTextField nombres, JTextField precioproducto, JTextField stock) {
        ModeloProducto producto = new ModeloProducto();
        producto.setNombreProducto(nombres.getText());
        producto.setPrecioProducto(Double.parseDouble(precioproducto.getText()));
        producto.setStcokProducto(Integer.parseInt(stock.getText()));

        productoDAO.agregarProducto(producto);
        JOptionPane.showMessageDialog(null, "Se guardó correctamente");
    }

    public void Seleccionar(JTable totalproducto, JTextField id, JTextField nombres, JTextField precioproducto, JTextField stock) {
        int fila = totalproducto.getSelectedRow();

        if (fila >= 0) {
            id.setText(totalproducto.getValueAt(fila, 0).toString());
            nombres.setText(totalproducto.getValueAt(fila, 1).toString());
            precioproducto.setText(totalproducto.getValueAt(fila, 2).toString());
            stock.setText(totalproducto.getValueAt(fila, 3).toString());
        }
    }

    public void ModificarProducto(JTextField id, JTextField nombres, JTextField precioproducto, JTextField stock) {
        ModeloProducto producto = new ModeloProducto();
        producto.setIdProducto(Integer.parseInt(id.getText()));
        producto.setNombreProducto(nombres.getText());
        producto.setPrecioProducto(Double.parseDouble(precioproducto.getText()));
        producto.setStcokProducto(Integer.parseInt(stock.getText()));

        productoDAO.modificarProducto(producto);
        JOptionPane.showMessageDialog(null, "Se modificó correctamente");
    }

    public void limpiarCamposProducto(JTextField id, JTextField nombres, JTextField precioproducto, JTextField stock) {
        id.setText("");
        nombres.setText("");
        precioproducto.setText("");
        stock.setText("");
    }

    public void EliminarProductos(JTextField id) {
        int productoId = Integer.parseInt(id.getText());
        productoDAO.eliminarProducto(productoId);
        JOptionPane.showMessageDialog(null, "Se eliminó correctamente");
    }
}

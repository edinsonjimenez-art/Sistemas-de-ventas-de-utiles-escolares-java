
package DAOImpl;

import Conexion.ConexionOracle;
import DAO.ProductoDAO;
import Modelos.ModeloProducto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ProductoDAOImpl  implements ProductoDAO{
    
    private ConexionOracle conexion;

    public ProductoDAOImpl() {
        this.conexion = new ConexionOracle();
    }

    @Override
    public void agregarProducto(ModeloProducto producto) {
        String consulta = "INSERT INTO producto (idproducto, nombre, precioproducto, stock) VALUES (seq_producto.NEXTVAL, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setString(1, producto.getNombreProducto());
            ps.setDouble(2, producto.getPrecioProducto());
            ps.setInt(3, producto.getStcokProducto());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public ModeloProducto buscarPorId(int id) {
        String consulta = "SELECT * FROM producto WHERE idproducto = ?";
        ModeloProducto producto = null;
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                producto = new ModeloProducto();
                producto.setIdProducto(rs.getInt("idproducto"));
                producto.setNombreProducto(rs.getString("nombre"));
                producto.setPrecioProducto(rs.getDouble("precioproducto"));
                producto.setStcokProducto(rs.getInt("stock"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return producto;
    }

    @Override
    public List<ModeloProducto> obtenerTodosLosProductos() {
        List<ModeloProducto> productos = new ArrayList<>();
        String consulta = "SELECT * FROM producto";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(consulta);
            while (rs.next()) {
                ModeloProducto producto = new ModeloProducto();
                producto.setIdProducto(rs.getInt("idproducto"));
                producto.setNombreProducto(rs.getString("nombre"));
                producto.setPrecioProducto(rs.getDouble("precioproducto"));
                producto.setStcokProducto(rs.getInt("stock"));
                productos.add(producto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return productos;
    }

    @Override
    public void modificarProducto(ModeloProducto producto) {
        String consulta = "UPDATE producto SET nombre = ?, precioproducto = ?, stock = ? WHERE idproducto = ?";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setString(1, producto.getNombreProducto());
            ps.setDouble(2, producto.getPrecioProducto());
            ps.setInt(3, producto.getStcokProducto());
            ps.setInt(4, producto.getIdProducto());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public void eliminarProducto(int id) {
        String consulta = "DELETE FROM producto WHERE idproducto = ?";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    
}

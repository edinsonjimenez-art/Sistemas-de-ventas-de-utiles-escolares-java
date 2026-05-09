
package DAOImpl;

import Conexion.ConexionOracle;
import DAO.VentaDAO;
import Modelos.ModeloVenta;
import java.sql.*;


public class VentaDAOImpl implements VentaDAO {
    
   private ConexionOracle conexion;

    public VentaDAOImpl() {
        this.conexion = new ConexionOracle();
    }

    @Override
    public void agregarVenta(ModeloVenta venta) {
        String consulta = "INSERT INTO factura (idfactura, fechaFactura, fkcliente) VALUES (seq_factura.NEXTVAL, SYSDATE, ?)";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setInt(1, venta.getIdCliente());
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
    public int obtenerUltimaFactura() {
        String consulta = "SELECT MAX(idfactura) AS ultima FROM factura";
        Connection conn = null;
        int idFactura = -1;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idFactura = rs.getInt("ultima");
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
        return idFactura;
    }

    @Override
    public void agregarDetalleVenta(int idFactura, int idProducto, int cantidad, double precioVenta) {
        String consulta = "INSERT INTO details (iddetalle, fkfactura, fkproducto, cantidad, precioventa) VALUES (seq_details.NEXTVAL, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setInt(1, idFactura);
            ps.setInt(2, idProducto);
            ps.setInt(3, cantidad);
            ps.setDouble(4, precioVenta);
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
    public void actualizarStock(int idProducto, int cantidad) {
        String consulta = "UPDATE producto SET stock = stock - ? WHERE idproducto = ?";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setInt(1, cantidad);
            ps.setInt(2, idProducto);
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


package DAOImpl;
import Conexion.ConexionOracle;
import DAO.ClienteDAO;
import Modelos.ModeloCliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class ClienteDAOImpl implements ClienteDAO {
    
    private ConexionOracle conexion;

    public ClienteDAOImpl() {
        this.conexion = new ConexionOracle();
    }

    @Override
    public void agregarCliente(ModeloCliente cliente) {
        String consulta = "INSERT INTO cliente (idcliente, nombres, appaterno, apmaterno) VALUES (seq_cliente.NEXTVAL, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApPaterno());
            ps.setString(3, cliente.getApMaterno());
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
    public ModeloCliente buscarPorId(int id) {
        String consulta = "SELECT * FROM cliente WHERE idcliente = ?";
        ModeloCliente cliente = null;
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new ModeloCliente();
                cliente.setIdCliente(rs.getInt("idcliente"));
                cliente.setNombres(rs.getString("nombres"));
                cliente.setApPaterno(rs.getString("appaterno"));
                cliente.setApMaterno(rs.getString("apmaterno"));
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
        return cliente;
    }

    @Override
    public List<ModeloCliente> obtenerTodosLosClientes() {
        List<ModeloCliente> clientes = new ArrayList<>();
        String consulta = "SELECT * FROM cliente";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(consulta);
            while (rs.next()) {
                ModeloCliente cliente = new ModeloCliente();
                cliente.setIdCliente(rs.getInt("idcliente"));
                cliente.setNombres(rs.getString("nombres"));
                cliente.setApPaterno(rs.getString("appaterno"));
                cliente.setApMaterno(rs.getString("apmaterno"));
                clientes.add(cliente);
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
        return clientes;
    }

    @Override
    public void modificarCliente(ModeloCliente cliente) {
        String consulta = "UPDATE cliente SET nombres = ?, appaterno = ?, apmaterno = ? WHERE idcliente = ?";
        Connection conn = null;
        try {
            conn = conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(consulta);
            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApPaterno());
            ps.setString(3, cliente.getApMaterno());
            ps.setInt(4, cliente.getIdCliente());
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
    public void eliminarCliente(int id) {
        String consulta = "DELETE FROM cliente WHERE idcliente = ?";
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

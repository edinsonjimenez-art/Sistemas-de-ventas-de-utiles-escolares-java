
package Controlador;

import Utils.EstiloTabla;
import com.toedter.calendar.JDateChooser;
import java.sql.PreparedStatement;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class ControladorReportes {
    
    
    public void BuscarFacturaMostrarDatosCliente(
            JTextField numeroFactura,
            JLabel numeroFacturaEncontrado,
            JLabel fechaFacturaEncontrado,
            JLabel nombrecliente,
            JLabel appaterno,
            JLabel apmaterno) {
        Conexion.ConexionOracle objetoConexion = new Conexion.ConexionOracle();
        try {
            String consulta = "SELECT DISTINCT idfactura, fechaFactura, nombres, appaterno, apmaterno " +
                             "FROM v_factura_completa WHERE idfactura = ?";
            PreparedStatement ps = objetoConexion.conectar().prepareStatement(consulta);
            ps.setInt(1, Integer.parseInt(numeroFactura.getText()));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                numeroFacturaEncontrado.setText(String.valueOf(rs.getInt("idfactura")));
                fechaFacturaEncontrado.setText(rs.getDate("fechaFactura").toString());
                nombrecliente.setText(rs.getString("nombres"));
                appaterno.setText(rs.getString("appaterno"));
                apmaterno.setText(rs.getString("apmaterno"));
            } else {
                numeroFacturaEncontrado.setText("");
                fechaFacturaEncontrado.setText("");
                nombrecliente.setText("");
                appaterno.setText("");
                apmaterno.setText("");
                JOptionPane.showMessageDialog(null, "No se encontro la factura");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar la factura: " + e.toString());
        } finally {
            objetoConexion.desconectar();
        }
    }

    public void BuscaFacturaMostrarDatosProductos(
            JTextField numeroFactura,
            JTable tablaProductos,
            JLabel IVA,
            JLabel total) {
        Conexion.ConexionOracle objetoConexion = new Conexion.ConexionOracle();
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("N.Producto");
        modelo.addColumn("Cantidad");
        modelo.addColumn("PrecioVenta");
        modelo.addColumn("Subtotal");
        tablaProductos.setModel(modelo);
        try {
            String consulta = "SELECT nombre_producto, cantidad, precioVenta " +
                             "FROM v_factura_completa WHERE idfactura = ?";
            PreparedStatement ps = objetoConexion.conectar().prepareStatement(consulta);
            ps.setInt(1, Integer.parseInt(numeroFactura.getText()));
            ResultSet rs = ps.executeQuery();
            double totalFactura = 0.0;
            double valorIVA = 0.18;
            DecimalFormat formato = new DecimalFormat("#.##");
            while (rs.next()) {
                String nombreProducto = rs.getString("nombre_producto");
                int cantidad = rs.getInt("cantidad");
                double precioVenta = rs.getDouble("precioVenta");
                double subtotal = cantidad * precioVenta;
                totalFactura += subtotal;
                modelo.addRow(new Object[]{nombreProducto, cantidad, precioVenta, subtotal});
            }
            double totalIVA = totalFactura * valorIVA;
            IVA.setText(String.format("%.2f", totalIVA));
            total.setText(String.format("%.2f", totalFactura));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al mostrar los productos de la factura: " + e.toString());
        } finally {
            objetoConexion.desconectar();
        }
        EstiloTabla.aplicarEstiloTablaProductos(tablaProductos);
    }

    public void mostrarTotalVentaPorfecha(
            JDateChooser desde,
            JDateChooser hasta,
            JTable tablaVentas,
            JLabel totalGeneral) {
        Conexion.ConexionOracle objetoConexion = new Conexion.ConexionOracle();
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("id_Factura");
        modelo.addColumn("Fecha_Factura");
        modelo.addColumn("Nombre_Producto");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Precio_Venta");
        modelo.addColumn("Subtotal");
        tablaVentas.setModel(modelo);
        try {
            java.util.Date fechaDesde = desde.getDate();
            java.util.Date fechaHasta = hasta.getDate();
            if (fechaDesde == null || fechaHasta == null) {
                JOptionPane.showMessageDialog(null, "Por favor selecciona ambas fechas.");
                return;
            }
            java.sql.Date fechaDesdeSQL = new java.sql.Date(fechaDesde.getTime());
            java.sql.Date fechaHastaSQL = new java.sql.Date(fechaHasta.getTime());
            String consulta = "SELECT idfactura, fechaFactura, nombre_producto, cantidad, precioVenta " +
                             "FROM v_ventas_rango_fechas " +
                             "WHERE TRUNC(fechaFactura) BETWEEN TO_DATE(?, 'YYYY-MM-DD') AND TO_DATE(?, 'YYYY-MM-DD')";
            PreparedStatement ps = objetoConexion.conectar().prepareStatement(consulta);
            ps.setString(1, fechaDesdeSQL.toString());
            ps.setString(2, fechaHastaSQL.toString());
            ResultSet rs = ps.executeQuery();
            DecimalFormat formato = new DecimalFormat("#.00");
            double totalGeneralFacturas = 0.0;
            double subtotalFacturaActual = 0.0;
            int facturaAnterior = -1;
            while (rs.next()) {
                int idFactura = rs.getInt("idfactura");
                Date fechaFactura = rs.getDate("fechaFactura");
                String nombreProducto = rs.getString("nombre_producto");
                int cantidad = rs.getInt("cantidad");
                double precioVenta = rs.getDouble("precioVenta");
                double subtotal = cantidad * precioVenta;
                if (facturaAnterior != -1 && idFactura != facturaAnterior) {
                    modelo.addRow(new Object[]{"", "", "Subtotal Factura " + facturaAnterior, "", "", formato.format(subtotalFacturaActual)});
                    totalGeneralFacturas += subtotalFacturaActual;
                    subtotalFacturaActual = 0.0;
                }
                modelo.addRow(new Object[]{
                        idFactura,
                        fechaFactura,
                        nombreProducto,
                        cantidad,
                        formato.format(precioVenta),
                        formato.format(subtotal)
                });
                subtotalFacturaActual += subtotal;
                facturaAnterior = idFactura;
            }
            if (facturaAnterior != -1) {
                modelo.addRow(new Object[]{"", "", "Subtotal Factura " + facturaAnterior, "", "", formato.format(subtotalFacturaActual)});
                totalGeneralFacturas += subtotalFacturaActual;
            } else {
                JOptionPane.showMessageDialog(null, "No se encontraron registros en ese rango de fechas.");
            }
            totalGeneral.setText("S/ " + formato.format(totalGeneralFacturas));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar ingresos por fechas: " + e.getMessage());
            e.printStackTrace();
        } finally {
            objetoConexion.desconectar();
        }
        EstiloTabla.aplicarEstiloTablaVentas(tablaVentas);
        for (int i = 0; i < tablaVentas.getColumnCount(); i++) {
            tablaVentas.setDefaultEditor(tablaVentas.getColumnClass(i), null);
        }
    }
 
}

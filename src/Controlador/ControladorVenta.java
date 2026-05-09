
package Controlador;
import DAO.VentaDAO;
import DAOImpl.VentaDAOImpl;
import Modelos.ModeloVenta;
import Utils.EstiloTabla;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;



public class ControladorVenta {
    private VentaDAO ventaDAO;

    public ControladorVenta() {
        this.ventaDAO = new VentaDAOImpl();
    }
    
    public void BuscarProducto (JTextField nombreProducto, JTable tablaproductos){
        
        Conexion.ConexionOracle objetoConexion = new  Conexion.ConexionOracle ();
        Modelos.ModeloProducto objetoProducto = new  Modelos.ModeloProducto ();
        
        DefaultTableModel modelo  = new DefaultTableModel ();
        modelo.addColumn("id");
        modelo.addColumn("NombreProducto");
        modelo.addColumn("PrecioProducto");
        modelo.addColumn("Stock");
        
        tablaproductos.setModel(modelo);
        
        try {
            
            String consulta = "SELECT * FROM producto WHERE nombre LIKE ?";
            PreparedStatement ps = objetoConexion.conectar().prepareStatement(consulta);
            ps.setString(1, "%" + nombreProducto.getText() + "%");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()){
                objetoProducto.setIdProducto(rs.getInt("idproducto"));
                objetoProducto.setNombreProducto(rs.getString("nombre"));
                objetoProducto.setPrecioProducto(rs.getDouble("precioproducto"));
                objetoProducto.setStcokProducto(rs.getInt("stock"));
                
                modelo.addRow(new Object[]{
                    objetoProducto.getIdProducto(),
                    objetoProducto.getNombreProducto(), 
                    objetoProducto.getPrecioProducto(), 
                    objetoProducto.getStcokProducto()});
                    
            }
            
            tablaproductos.setModel(modelo);
            
            
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Erro al mostrar" + e.toString());
        
        } 
        
        finally {
             objetoConexion.desconectar();      
        }
        
        for (int column = 0; column <tablaproductos.getColumnCount(); column++){
            
            Class <?> columnClass = tablaproductos.getColumnClass(column); 
            tablaproductos.setDefaultEditor(columnClass, null);
            
        }
        
        
      EstiloTabla.aplicarEstiloTablaBusqueda(tablaproductos);
        
        
    }
    
   public void SeleccionarProductoVenta
         (       JTable tablaProducto,
                 JTextField id, 
                 JTextField nombres, 
                 JTextField precioProducto, 
                 JTextField stock,
                 JTextField precioFinal
         ) {
             
             
        int fila =  tablaProducto.getSelectedRow();
        
        try{
            
            if (fila>=0){
               id.setText(tablaProducto.getValueAt(fila, 0).toString());
               nombres.setText(tablaProducto.getValueAt(fila, 1).toString());
               precioProducto.setText(tablaProducto.getValueAt(fila, 2).toString());
               stock.setText(tablaProducto.getValueAt(fila, 3).toString());
              precioFinal.setText(tablaProducto.getValueAt(fila, 2).toString());
                
            }
            
        } catch (Exception e) {
            
             JOptionPane.showMessageDialog(null, "Erro de seleccion" + e.toString());
        
            
        }
             
             
   }
    
         public void BuscarCliente (JTextField nombreCliente, JTable tablaclientes){
        
        Conexion.ConexionOracle objetoConexion = new  Conexion.ConexionOracle ();
        Modelos.ModeloCliente objetoCliente = new  Modelos.ModeloCliente();
        
        DefaultTableModel modelo  = new DefaultTableModel ();
        modelo.addColumn("id");
        modelo.addColumn("Nombres");
        modelo.addColumn("ApPaterno");
        modelo.addColumn("ApMaterno");
        
        tablaclientes.setModel(modelo);
        
        try {
            
            String consulta = "SELECT * FROM cliente WHERE nombres LIKE ?";
            PreparedStatement ps = objetoConexion.conectar().prepareStatement(consulta);
            ps.setString(1, "%" + nombreCliente.getText() + "%");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()){
               objetoCliente.setIdCliente(rs.getInt("idcliente"));
               objetoCliente.setNombres(rs.getString("nombres"));
               objetoCliente.setApPaterno(rs.getString("appaterno"));
               objetoCliente.setApMaterno(rs.getString("apmaterno"));
                
                modelo.addRow(new Object[]{
                    objetoCliente.getIdCliente(),
                    objetoCliente.getNombres(), 
                    objetoCliente.getApPaterno(), 
                    objetoCliente.getApMaterno()});
                    
            }
            
            tablaclientes.setModel(modelo);
            
            
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Erro al mostrar" + e.toString());
        
        } 
        
        finally {
             objetoConexion.desconectar();      
        }
        
        for (int column = 0; column <tablaclientes.getColumnCount(); column++){
            
            Class <?> columnClass = tablaclientes.getColumnClass(column); 
            tablaclientes.setDefaultEditor(columnClass, null);
            
        }
        
        EstiloTabla.aplicarEstiloTablaBusqueda(tablaclientes);
        
    }
         
          public void SeleccionarClienteVenta
         (       JTable tablaCliente,
                 JTextField id, 
                 JTextField nombres, 
                 JTextField appaterno, 
                 JTextField apmaterno
               
         ) {
             
             
        int fila =  tablaCliente.getSelectedRow();
        
        try{
            
            if (fila>=0){
               id.setText(tablaCliente.getValueAt(fila, 0).toString());
               nombres.setText(tablaCliente.getValueAt(fila, 1).toString());
              appaterno.setText(tablaCliente.getValueAt(fila, 2).toString());
               apmaterno.setText(tablaCliente.getValueAt(fila, 3).toString());
             
                
            }
            
        } catch (Exception e) {
            
             JOptionPane.showMessageDialog(null, "Erro de seleccion" + e.toString());
     
        }
          
   }
         
   public void pasarProductosVenta(JTable tablaResumen,  
       JTextField idproducto,  
       JTextField nombreProducto, 
       JTextField precioProducto, 
       JTextField cantidadVenta,
       JTextField stock) {
   
   DefaultTableModel modelo = (DefaultTableModel) tablaResumen.getModel();
   
   
   if(idproducto.getText().trim().isEmpty() || nombreProducto.getText().trim().isEmpty() || 
      precioProducto.getText().trim().isEmpty() || cantidadVenta.getText().trim().isEmpty()) {
      JOptionPane.showMessageDialog(null, "Todos los campos son requeridos", "Error", JOptionPane.ERROR_MESSAGE);
      return;
   }

   try {
      
       int stockDisponible = Integer.parseInt(stock.getText().trim());
       String idProducto = idproducto.getText().trim();
       String nProducto = nombreProducto.getText().trim();
       BigDecimal precioUnitario = new BigDecimal(precioProducto.getText().trim());
       int cantidad = Integer.parseInt(cantidadVenta.getText().trim());

     
       if(cantidad <= 0) {
           JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor a cero", "Error", JOptionPane.ERROR_MESSAGE);
           return;
       }
       
       if(cantidad > stockDisponible) {
         
           JOptionPane.showMessageDialog(null, String.format("Stock insuficiente\nSolicitado: %d | Disponible: %d", cantidad, stockDisponible), 
               "Error de stock", JOptionPane.WARNING_MESSAGE);
           return;
       }

       
       for(int i = 0; i < modelo.getRowCount(); i++) {
           if(modelo.getValueAt(i, 0).toString().equals(idProducto)) {
               
               int opcion = JOptionPane.showConfirmDialog(null, "El producto ya está en la venta. ¿Desea actualizar la cantidad?", 
                   "Producto duplicado", JOptionPane.YES_NO_OPTION);
               
               if(opcion == JOptionPane.YES_OPTION) {
                   
                   int cantidadActual = (int) modelo.getValueAt(i, 3);
                   int nuevaCantidad = cantidadActual + cantidad;
                   
                   if(nuevaCantidad > stockDisponible) {
                       JOptionPane.showMessageDialog(null, "No hay suficiente stock para la cantidad adicional", 
                           "Error", JOptionPane.ERROR_MESSAGE);
                       return;
                   }
                   
                   modelo.setValueAt(nuevaCantidad, i, 3);
                   BigDecimal nuevoSubtotal = precioUnitario.multiply(new BigDecimal(nuevaCantidad))
                                                         .setScale(2, RoundingMode.HALF_UP);
                   modelo.setValueAt(nuevoSubtotal.doubleValue(), i, 4);
               }
               return;
           }
       }

      
       BigDecimal subtotal = precioUnitario.multiply(new BigDecimal(cantidad))
                                         .setScale(2, RoundingMode.HALF_UP);

       
       modelo.addRow(new Object[] {
           idProducto, 
           nProducto, 
           precioUnitario.doubleValue(), 
           cantidad, 
           subtotal.doubleValue() 
       });
       
      
       cantidadVenta.setText("");
       cantidadVenta.requestFocus();
       
   } catch(NumberFormatException e) {
      
       JOptionPane.showMessageDialog(null, 
           "Por favor ingrese valores numéricos válidos", 
           "Error de formato", JOptionPane.ERROR_MESSAGE);
   } catch(Exception e) {
       JOptionPane.showMessageDialog(null, 
           "Ocurrió un error inesperado: " + e.getMessage(), 
           "Error", JOptionPane.ERROR_MESSAGE);
   }
   
   EstiloTabla.aplicarEstiloTablaResumen(tablaResumen);
}
   
   public void eliminarproductosSeleccionadosResumenVenta(JTable tablaResumen) {
    
    if(tablaResumen.getModel() == null) {
        JOptionPane.showMessageDialog(null, "No hay datos en la tabla para eliminar", 
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    DefaultTableModel modelo = (DefaultTableModel) tablaResumen.getModel();
    
   
    int[] filasSeleccionadas = tablaResumen.getSelectedRows();
    
   
    if(filasSeleccionadas.length == 0) {
        JOptionPane.showMessageDialog(null, 
            "Seleccione al menos una fila para eliminar", 
            "Advertencia", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
       
        int confirmacion = JOptionPane.showConfirmDialog(null,
            "¿Está seguro que desea eliminar los " + filasSeleccionadas.length + " productos seleccionados?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if(confirmacion == JOptionPane.YES_OPTION) {
            
            for(int i = filasSeleccionadas.length - 1; i >= 0; i--) {
                modelo.removeRow(filasSeleccionadas[i]);
            }
            
            
            JOptionPane.showMessageDialog(null,
                filasSeleccionadas.length + " producto(s) eliminado(s) correctamente",
                "Operación exitosa",
                JOptionPane.INFORMATION_MESSAGE);
        }
        
    } catch(Exception e) {
        
        JOptionPane.showMessageDialog(null, "Error al eliminar productos: " + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE);
        
       
        System.err.println("Error al eliminar productos: " + e.toString());
    }
}
   
   public void calcularTotalPagar(JTable tablaResumen, JLabel IVA, JLabel totalPagar) {
    DefaultTableModel modelo = (DefaultTableModel) tablaResumen.getModel();
    BigDecimal totalSubtotal = BigDecimal.ZERO;
    BigDecimal ivaPorcentaje = new BigDecimal("0.18"); 
    
 
    for (int i = 0; i < modelo.getRowCount(); i++) {
        Object valor = modelo.getValueAt(i, 4); 
        if (valor != null) {
            BigDecimal subtotal = new BigDecimal(valor.toString());
            totalSubtotal = totalSubtotal.add(subtotal);
        }
    }
    
    
    BigDecimal totalIva = totalSubtotal.multiply(ivaPorcentaje)
                            .setScale(2, RoundingMode.HALF_UP);
    

    DecimalFormat formato = new DecimalFormat("#0.00");
    
    totalPagar.setText(formato.format(totalSubtotal));
    IVA.setText(formato.format(totalIva));
}
   
  public void crearFacturta(JTextField codCliente){
        ModeloVenta venta = new ModeloVenta();
        venta.setIdCliente(Integer.parseInt(codCliente.getText()));
        ventaDAO.agregarVenta(venta);
        JOptionPane.showMessageDialog(null, "Factura creada correctamente");
}
   
   public void realizarVenta(JTable tablaResumenVenta) {
    int idFactura = ventaDAO.obtenerUltimaFactura();
        if (idFactura == -1) {
            JOptionPane.showMessageDialog(null, "No se pudo obtener el ID de la factura.");
            return;
        }

        for (int i = 0; i < tablaResumenVenta.getRowCount(); i++) {
            int idProducto = Integer.parseInt(tablaResumenVenta.getValueAt(i, 0).toString());
            int cantidad = Integer.parseInt(tablaResumenVenta.getValueAt(i, 3).toString());
            double precioVenta = Double.parseDouble(tablaResumenVenta.getValueAt(i, 2).toString());

            ventaDAO.agregarDetalleVenta(idFactura, idProducto, cantidad, precioVenta);
            ventaDAO.actualizarStock(idProducto, cantidad);
        }
        JOptionPane.showMessageDialog(null, "Venta realizada con éxito");
    }
   
   public void limpiarCamposLuegoVenta (
           JTextField buscarCliente,
           JTable tablaCliente, 
           JTextField buscarProducto, 
           JTable tablaProducto,
           JTextField selectIdCliente, 
           JTextField selectNombreCliente,
           JTextField selectAppaternoCliente,
           JTextField selectApmaternoCliente,
           JTextField selectIdProducto,
           JTextField selectNombreProducto,
           JTextField selectPrecioProducto,
           JTextField selectStockProducto,
           JTextField precioVenta,
           JTextField cantidadVenta,
           JTable tablaresumen,
           JLabel IVA,
            JLabel total
       
           ){
       
       buscarCliente.setText("");
       buscarCliente.requestFocus();
       DefaultTableModel modeloCliente  = ( DefaultTableModel) tablaCliente.getModel();
       modeloCliente.setRowCount(0);
       
       
       buscarProducto.setText("");
       DefaultTableModel modeloProducto = ( DefaultTableModel) tablaProducto.getModel();
       modeloProducto.setRowCount(0);
       
       selectIdCliente.setText("");
       selectNombreCliente.setText("");
       selectAppaternoCliente.setText("");
       selectApmaternoCliente.setText("");
       
       selectIdProducto.setText("");
       selectNombreProducto.setText("");
       selectPrecioProducto.setText("");
       selectStockProducto.setText("");
       
       precioVenta.setText("");
       precioVenta.setEnabled(false);
       
       cantidadVenta.setText("");
       
       DefaultTableModel modeloResumenVenta = ( DefaultTableModel) tablaresumen.getModel();
       modeloResumenVenta.setRowCount(0);
       
       IVA.setText("----");
       total.setText("---");
       
       
       
   }
   
   public void  MostrarUltimaFactura(JLabel ultimaFactura){
       
       Conexion.ConexionOracle objetoConexion = new  Conexion.ConexionOracle ();
       
      try {
          
          String consulta = "SELECT MAX(idfactura) as Ultima_Factura FROM factura";
          PreparedStatement ps = objetoConexion.conectar() .prepareStatement(consulta);
          
          ResultSet rs = ps.executeQuery();
          
          if (rs.next()) {
             
              ultimaFactura.setText(String.valueOf(rs.getInt("ULTIMA_FACTURA")));
          
          }
               
           } catch (Exception e) {
               
               JOptionPane.showMessageDialog(null, "Error al  mostrar la ultima factura" + e.toString());
           } finally {
          
           objetoConexion.desconectar();  
          
           }  
   }
   
   
   
public String imprimirFacturaPDF(
    JTable tablaResumenVenta,
    JTextField idCliente,
    JTextField nombreCliente,
    JTextField apPaterno,
    JTextField apMaterno,
    JLabel totalPagar,
    JLabel iva
) {
    String nombreArchivo = "";
    try {
        // Localización en español
        Locale locale = new Locale("es", "ES");
        Date fechaActual = new Date();
        SimpleDateFormat formatoFecha = new SimpleDateFormat("EEEE dd 'de' MMMM 'de' yyyy", locale);
        SimpleDateFormat formatoHora = new SimpleDateFormat("hh:mm a", locale);

        String fechaFormateada = formatoFecha.format(fechaActual);
        String horaFormateada = formatoHora.format(fechaActual);

        // Nombre completo cliente
        String nombreCompleto = nombreCliente.getText() + " " + apPaterno.getText() + " " + apMaterno.getText();

        // Crear archivo
        nombreArchivo = "Boleta_" + nombreCompleto.replace(" ", "_") + "_" + System.currentTimeMillis() + ".pdf";
        Document documento = new Document(PageSize.A5, 36, 36, 36, 36); // Tamaño A5 tipo boleta
        PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
        documento.open();

       
        try {
            Image logo = Image.getInstance(getClass().getResource("/Img/Logo edu.png"));
            logo.scaleAbsolute(300, 60);
            logo.setAlignment(Image.ALIGN_CENTER);
            documento.add(logo);
        } catch (Exception e) {
            documento.add(new Paragraph(" "));
        }

        
        Paragraph titulo = new Paragraph("BOLETA DE VENTA", FontFactory.getFont("Courier", 14, Font.BOLD));
        titulo.setAlignment(Element.ALIGN_CENTER);
        documento.add(titulo);

        documento.add(new Paragraph("\nCliente: " + nombreCompleto, FontFactory.getFont("Courier", 11)));
        documento.add(new Paragraph("ID Cliente: " + idCliente.getText(), FontFactory.getFont("Courier", 11)));
        documento.add(new Paragraph("Fecha: " + fechaFormateada, FontFactory.getFont("Courier", 11)));
        documento.add(new Paragraph("Hora: " + horaFormateada + "\n", FontFactory.getFont("Courier", 11)));

        // Encabezado tipo boleta
        documento.add(new Paragraph("----------------------------------------", FontFactory.getFont("Courier", 11)));
        documento.add(new Paragraph("Producto         Cant  P.U.    Total", FontFactory.getFont("Courier", 11, Font.BOLD)));
        documento.add(new Paragraph("----------------------------------------", FontFactory.getFont("Courier", 11)));

        for (int i = 0; i < tablaResumenVenta.getRowCount(); i++) {
            String producto = tablaResumenVenta.getValueAt(i, 1).toString();
            String cantidad = tablaResumenVenta.getValueAt(i, 3).toString();
            String precioUnitario = tablaResumenVenta.getValueAt(i, 2).toString();
            String subtotal = tablaResumenVenta.getValueAt(i, 4).toString();

            // Recortar nombre si es largo y alinear en formato boleta
            String linea = String.format("%-16s %4s %6s %7s",
                    producto.length() > 16 ? producto.substring(0, 16) : producto,
                    cantidad,
                    precioUnitario,
                    subtotal
            );

            documento.add(new Paragraph(linea, FontFactory.getFont("Courier", 11)));
        }

        // Totales alineados
        documento.add(new Paragraph("----------------------------------------", FontFactory.getFont("Courier", 11)));
        documento.add(new Paragraph(String.format("IGV (18%%):             S/. %s", iva.getText()), FontFactory.getFont("Courier", 11)));
        documento.add(new Paragraph(String.format("TOTAL A PAGAR:         S/. %s", totalPagar.getText()), FontFactory.getFont("Courier", 11, Font.BOLD)));

        // Mensaje final
        documento.add(new Paragraph("\nGracias por su compra. ¡Vuelva pronto!", FontFactory.getFont("Courier", 11, Font.ITALIC)));

        documento.close();
        JOptionPane.showMessageDialog(null, "Boleta generada: " + nombreArchivo);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al generar boleta: " + e.getMessage());
        e.printStackTrace();
    }

    return nombreArchivo;
}
         
         
}

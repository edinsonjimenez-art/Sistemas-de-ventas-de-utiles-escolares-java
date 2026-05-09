
package Controlador;

import DAO.ClienteDAO;
import DAOImpl.ClienteDAOImpl;
import Modelos.ModeloCliente;
import Utils.EstiloTabla;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ControladorCliente  {
    
   private ClienteDAO clienteDAO;

    public ControladorCliente() {
        this.clienteDAO = new ClienteDAOImpl();
    }

    public void MostrarClientes(JTable tablaTotalclientes) {
        List<ModeloCliente> clientes = clienteDAO.obtenerTodosLosClientes();
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nombres");
        modelo.addColumn("ApPaterno");
        modelo.addColumn("ApMaterno");

        for (ModeloCliente cliente : clientes) {
            modelo.addRow(new Object[]{
                cliente.getIdCliente(),
                cliente.getNombres(),
                cliente.getApPaterno(),
                cliente.getApMaterno()
            });
        }

        tablaTotalclientes.setModel(modelo);
        EstiloTabla.aplicarEstiloTablaClientes(tablaTotalclientes);
    }

    public void AgregarCliente(JTextField nombres, JTextField appaterno, JTextField apmaterno) {
        ModeloCliente cliente = new ModeloCliente();
        cliente.setNombres(nombres.getText());
        cliente.setApPaterno(appaterno.getText());
        cliente.setApMaterno(apmaterno.getText());

        clienteDAO.agregarCliente(cliente);
        JOptionPane.showMessageDialog(null, "Se guardó correctamente");
    }

    public void Seleccionar(JTable totalcliente, JTextField id, JTextField nombres, JTextField appaterno, JTextField apmaterno) {
        int fila = totalcliente.getSelectedRow();

        if (fila >= 0) {
            id.setText(totalcliente.getValueAt(fila, 0).toString());
            nombres.setText(totalcliente.getValueAt(fila, 1).toString());
            appaterno.setText(totalcliente.getValueAt(fila, 2).toString());
            apmaterno.setText(totalcliente.getValueAt(fila, 3).toString());
        }
    }

    public void ModificarCliente(JTextField id, JTextField nombres, JTextField appaterno, JTextField apmaterno) {
        ModeloCliente cliente = new ModeloCliente();
        cliente.setIdCliente(Integer.parseInt(id.getText()));
        cliente.setNombres(nombres.getText());
        cliente.setApPaterno(appaterno.getText());
        cliente.setApMaterno(apmaterno.getText());

        clienteDAO.modificarCliente(cliente);
        JOptionPane.showMessageDialog(null, "Se modificó correctamente");
    }

    public void limpiarCamposClientes(JTextField id, JTextField nombres, JTextField appaterno, JTextField apmaterno) {
        id.setText("");
        nombres.setText("");
        appaterno.setText("");
        apmaterno.setText("");
    }

    public void EliminarClientes(JTextField id) {
        int clienteId = Integer.parseInt(id.getText());
        clienteDAO.eliminarCliente(clienteId);
        JOptionPane.showMessageDialog(null, "Se eliminó correctamente");
    }
    
}

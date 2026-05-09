
package Formularios;

import java.awt.Color;


public class Clientes extends javax.swing.JPanel {

   
    public Clientes() {
        initComponents();
        cargarClientes();
       
        
    }
    private void cargarClientes() {
        Controlador.ControladorCliente objetoCliente = new Controlador.ControladorCliente();
        objetoCliente.MostrarClientes(tbclientes); // tbclientes debe estar en tu formulario
        txtidcliente.setEnabled(false);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cliente = new javax.swing.JPanel();
        btnelimarcliente = new javax.swing.JButton();
        btnmodificarcliente = new javax.swing.JButton();
        btnguardarcliente = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        lblidclientes = new javax.swing.JLabel();
        lblnombresclientes = new javax.swing.JLabel();
        lblappaterno = new javax.swing.JLabel();
        lblapmaterno = new javax.swing.JLabel();
        txtidcliente = new javax.swing.JTextField();
        txtnombresclientes = new javax.swing.JTextField();
        txtappaterno = new javax.swing.JTextField();
        txtapmaterno = new javax.swing.JTextField();
        btnlimpiarclientes = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbclientes = new javax.swing.JTable();

        cliente.setBackground(new java.awt.Color(255, 255, 255));

        btnelimarcliente.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnelimarcliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/anular.png"))); // NOI18N
        btnelimarcliente.setText("Eliminar ");
        btnelimarcliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnelimarcliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnelimarclienteActionPerformed(evt);
            }
        });

        btnmodificarcliente.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnmodificarcliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/Modificar2.png"))); // NOI18N
        btnmodificarcliente.setText("Modificar");
        btnmodificarcliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnmodificarcliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmodificarclienteActionPerformed(evt);
            }
        });

        btnguardarcliente.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnguardarcliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/añadir compra.png"))); // NOI18N
        btnguardarcliente.setText("Guardar");
        btnguardarcliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnguardarcliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnguardarclienteActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        lblidclientes.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblidclientes.setText("ID:");

        lblnombresclientes.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblnombresclientes.setText("Nombres:");

        lblappaterno.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblappaterno.setText("Ap. Paterno:");

        lblapmaterno.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblapmaterno.setText("Ap. Materno: ");

        btnlimpiarclientes.setText("Limpiar ");
        btnlimpiarclientes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnlimpiarclientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlimpiarclientesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblidclientes)
                .addGap(18, 18, 18)
                .addComponent(txtidcliente, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblnombresclientes, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtnombresclientes, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblappaterno)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtappaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(lblapmaterno)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnlimpiarclientes, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtapmaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblidclientes)
                    .addComponent(txtidcliente)
                    .addComponent(lblnombresclientes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtnombresclientes)
                    .addComponent(lblappaterno, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtappaterno)
                    .addComponent(lblapmaterno, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtapmaterno))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnlimpiarclientes, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        jLabel5.setText("Click para seleccionar");

        tbclientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbclientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbclientesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbclientes);

        javax.swing.GroupLayout clienteLayout = new javax.swing.GroupLayout(cliente);
        cliente.setLayout(clienteLayout);
        clienteLayout.setHorizontalGroup(
            clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clienteLayout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addGroup(clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addGap(0, 108, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, clienteLayout.createSequentialGroup()
                .addContainerGap(763, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(165, 165, 165))
            .addGroup(clienteLayout.createSequentialGroup()
                .addGap(248, 248, 248)
                .addComponent(btnguardarcliente)
                .addGap(58, 58, 58)
                .addComponent(btnmodificarcliente)
                .addGap(31, 31, 31)
                .addComponent(btnelimarcliente)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        clienteLayout.setVerticalGroup(
            clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, clienteLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addGap(32, 32, 32)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(clienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnguardarcliente)
                    .addComponent(btnmodificarcliente)
                    .addComponent(btnelimarcliente, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(171, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cliente, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnguardarclienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarclienteActionPerformed
       Controlador.ControladorCliente objetoCliente = new Controlador.ControladorCliente();
       objetoCliente.AgregarCliente(txtnombresclientes, txtappaterno, txtapmaterno);
       objetoCliente.MostrarClientes(tbclientes);
      
        objetoCliente.limpiarCamposClientes(txtidcliente, txtnombresclientes, txtappaterno, txtapmaterno);
       
    }//GEN-LAST:event_btnguardarclienteActionPerformed

    private void tbclientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbclientesMouseClicked
      Controlador.ControladorCliente objetoCliente = new Controlador.ControladorCliente();
      objetoCliente.Seleccionar(tbclientes, txtidcliente,  txtnombresclientes, txtappaterno, txtapmaterno);
    }//GEN-LAST:event_tbclientesMouseClicked

    private void btnmodificarclienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmodificarclienteActionPerformed
       Controlador.ControladorCliente objetoCliente = new Controlador.ControladorCliente();
       objetoCliente.ModificarCliente(txtidcliente, txtnombresclientes, txtappaterno, txtapmaterno);
       objetoCliente.MostrarClientes(tbclientes);
       objetoCliente.limpiarCamposClientes(txtidcliente, txtnombresclientes, txtappaterno, txtapmaterno);
    }//GEN-LAST:event_btnmodificarclienteActionPerformed

    private void btnelimarclienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnelimarclienteActionPerformed
       Controlador.ControladorCliente objetoCliente = new Controlador.ControladorCliente();
       objetoCliente.EliminarClientes(txtidcliente);
       objetoCliente.MostrarClientes(tbclientes);
       objetoCliente.limpiarCamposClientes(txtidcliente, txtnombresclientes, txtappaterno, txtapmaterno);
        
    }//GEN-LAST:event_btnelimarclienteActionPerformed

    private void btnlimpiarclientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlimpiarclientesActionPerformed
       Controlador.ControladorCliente objetoCliente = new Controlador.ControladorCliente();
       objetoCliente.limpiarCamposClientes(txtidcliente, txtnombresclientes, txtappaterno, txtapmaterno);
    }//GEN-LAST:event_btnlimpiarclientesActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnelimarcliente;
    private javax.swing.JButton btnguardarcliente;
    private javax.swing.JButton btnlimpiarclientes;
    private javax.swing.JButton btnmodificarcliente;
    private javax.swing.JPanel cliente;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblapmaterno;
    private javax.swing.JLabel lblappaterno;
    private javax.swing.JLabel lblidclientes;
    private javax.swing.JLabel lblnombresclientes;
    private javax.swing.JTable tbclientes;
    private javax.swing.JTextField txtapmaterno;
    private javax.swing.JTextField txtappaterno;
    private javax.swing.JTextField txtidcliente;
    private javax.swing.JTextField txtnombresclientes;
    // End of variables declaration//GEN-END:variables
}

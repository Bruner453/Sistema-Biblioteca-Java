package interfaces;

public class FrmGestionEstudiantes extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmGestionEstudiantes.class.getName());

    /**
     * Creates new form FrmEstudiantes
     */
    public FrmGestionEstudiantes() {
        initComponents();
        this.setLocationRelativeTo(null); // Centra la ventana
        listarEstudiantes();              // Carga los datos en jTable1
    }

    public final void listarEstudiantes() {
        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Bloquea la edición de todas las celdas
            }
        };
        modelo.addColumn("ID / Código");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Carrera");
        modelo.addColumn("Correo");

        tblEstudiantes.setModel(modelo); // Usamos tu jTable1

        dao.EstudianteDAO dao = new dao.EstudianteDAO();
        java.util.List<modelo.Estudiante> lista = dao.listarTodo();

        Object[] fila = new Object[5];
        for (modelo.Estudiante est : lista) {
            fila[0] = est.getIdEstudiante();
            fila[1] = est.getNombre();
            fila[2] = est.getApellido();
            fila[3] = est.getCarrera(); // txtCodigo actúa como Carrera en la interfaz
            fila[4] = est.getCorreo();
            modelo.addRow(fila);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtIdEstudiante = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        txtCarrera = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEstudiantes = new javax.swing.JTable();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ID Estudiante:");

        jLabel2.setText("Nombre:");

        jLabel3.setText("Apellido:");

        jLabel4.setText("Carrera:");

        jLabel5.setText("Correo:");

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(this::btnModificarActionPerformed);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        tblEstudiantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellido", "Carrera", "Correo"
            }
        ));
        tblEstudiantes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblEstudiantesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblEstudiantes);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCarrera)
                            .addComponent(txtCorreo)
                            .addComponent(txtNombre)
                            .addComponent(txtApellido)
                            .addComponent(txtIdEstudiante))
                        .addGap(86, 86, 86)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnModificar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)
                            .addComponent(btnRegistrar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnVolver, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 562, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtIdEstudiante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRegistrar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModificar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnVolver)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtNombre.setText("");
        txtApellido.setText("");
        txtCarrera.setText(""); // 
        txtCorreo.setText("");
        txtIdEstudiante.requestFocus();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
// 1. Validacion
        if (txtIdEstudiante.getText().isEmpty() || txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, complete los campos principales (ID, Nombre y Apellido).");
            return;
        }

        // 2. Actualizacion de variables
        modelo.Estudiante estudiante = new modelo.Estudiante();
        estudiante.setIdEstudiante(txtIdEstudiante.getText().trim());
        estudiante.setNombre(txtNombre.getText().trim());
        estudiante.setApellido(txtApellido.getText().trim());
        estudiante.setCarrera(txtCarrera.getText().trim()); // txtCodigo guarda la carrera
        estudiante.setCorreo(txtCorreo.getText().trim());

        // 3. DAO
        dao.EstudianteDAO dao = new dao.EstudianteDAO();
        if (dao.registrar(estudiante)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Estudiante registrado con éxito.");
            btnLimpiarActionPerformed(evt); // Limpiamos cajas
            listarEstudiantes();            // Recargamos la tabla
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al registrar el estudiante. Puede que el ID ya exista.");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
// 1. Validacion de campos obligatorios
        if (txtIdEstudiante.getText().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, ingrese el ID/Código del estudiante que desea modificar.");
            return;
        }

        // 2. Creacion de estudiantes
        modelo.Estudiante estudiante = new modelo.Estudiante();
        estudiante.setIdEstudiante(txtIdEstudiante.getText().trim());
        estudiante.setNombre(txtNombre.getText().trim());
        estudiante.setApellido(txtApellido.getText().trim());
        estudiante.setCarrera(txtCarrera.getText().trim());
        estudiante.setCorreo(txtCorreo.getText().trim());

        // 3.modificación en el DAO
        dao.EstudianteDAO dao = new dao.EstudianteDAO();
        if (dao.modificar(estudiante)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Datos del estudiante actualizados con éxito.");
            btnLimpiarActionPerformed(evt); // Limpia los campos
            listarEstudiantes();            // Refresca la tabla tblEstudiantes
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al modificar. Asegúrese de que el ID sea correcto.");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
// 1. Validacion de campos obligatiorios
        if (txtIdEstudiante.getText().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, ingrese el ID/Código del estudiante que desea eliminar.");
            return;
        }

        // 2. Confirmación para evitar accidentes
        int rpta = javax.swing.JOptionPane.showConfirmDialog(this,
                "¿Está seguro de que desea eliminar al estudiante con ID: " + txtIdEstudiante.getText() + "?",
                "Confirmar Eliminación",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (rpta == javax.swing.JOptionPane.YES_OPTION) {
            String id = txtIdEstudiante.getText().trim();
            dao.EstudianteDAO dao = new dao.EstudianteDAO();

            // 3. Ejecutamos el borrado en el DAO
            if (dao.eliminar(id)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Estudiante eliminado con éxito.");
                btnLimpiarActionPerformed(evt); // Limpiamos las cajas
                listarEstudiantes();            // Refrescamos la tabla
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error al eliminar el estudiante. Verifique que el ID exista.");
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void tblEstudiantesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEstudiantesMouseClicked
        int fila = tblEstudiantes.getSelectedRow();

        if (fila != -1) {
            txtIdEstudiante.setText(tblEstudiantes.getValueAt(fila, 0).toString());
            txtNombre.setText(tblEstudiantes.getValueAt(fila, 1).toString());
            txtApellido.setText(tblEstudiantes.getValueAt(fila, 2).toString());
            txtCarrera.setText(tblEstudiantes.getValueAt(fila, 3).toString());
            txtCorreo.setText(tblEstudiantes.getValueAt(fila, 4).toString());
        }
    }//GEN-LAST:event_tblEstudiantesMouseClicked

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed

        FrmMenuPrincipal menu = new FrmMenuPrincipal(); 
        menu.setVisible(true);


        this.dispose();        
    }//GEN-LAST:event_btnVolverActionPerformed
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmGestionEstudiantes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblEstudiantes;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCarrera;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtIdEstudiante;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}

package vistaSprints;

import java.awt.Color;
import javax.swing.JOptionPane;
import modelo.Sprints;
import modelo.Tarea;
import servicios.ServiciosSprints;
import servicios.ServiciosTarea;

public class ConfirmarSprintsAgregar extends javax.swing.JFrame {

    Tarea t;
    ServiciosSprints servicio;
    ServiciosTarea servicioTarea;

    public ConfirmarSprintsAgregar(Tarea t, ServiciosSprints servicio, ServiciosTarea servicioTarea) {
        initComponents();
        this.servicioTarea = servicioTarea;
        this.t = t;
        this.servicio = servicio;
        
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtNombre = new javax.swing.JTextField();
        txtDescripcion = new javax.swing.JTextField();
        cmbDuracion = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        btnAgregarSprints = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtNombre.setBackground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(null);
        jPanel1.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 120, 30));

        txtDescripcion.setBackground(new java.awt.Color(255, 255, 255));
        txtDescripcion.setBorder(null);
        txtDescripcion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDescripcionActionPerformed(evt);
            }
        });
        txtDescripcion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDescripcionKeyTyped(evt);
            }
        });
        jPanel1.add(txtDescripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 120, 120, 30));

        cmbDuracion.setBackground(new java.awt.Color(255, 255, 255));
        cmbDuracion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 semana", "2 semanas", "3 semanas", "4 semanas" }));
        cmbDuracion.setBorder(null);
        jPanel1.add(cmbDuracion, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 190, 120, 30));

        jPanel2.setBackground(new java.awt.Color(255, 153, 153));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("INFORMACIÓN DE SPRINTS");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, 317, 30));
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/proyecto.png"))); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 20, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 640, 70));

        jLabel16.setFont(new java.awt.Font("Calibri", 1, 13)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 0, 0));
        jLabel16.setText("Dureación");
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 170, 60, 20));

        btnAgregarSprints.setBackground(new java.awt.Color(255, 153, 153));
        btnAgregarSprints.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnAgregarSprints.setForeground(new java.awt.Color(0, 0, 0));
        btnAgregarSprints.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/agregar.png"))); // NOI18N
        btnAgregarSprints.setText("Agregar");
        btnAgregarSprints.setBorder(null);
        btnAgregarSprints.setContentAreaFilled(false);
        btnAgregarSprints.setFocusable(false);
        btnAgregarSprints.setOpaque(true);
        btnAgregarSprints.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnAgregarSprintsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnAgregarSprintsMouseExited(evt);
            }
        });
        btnAgregarSprints.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarSprintsActionPerformed(evt);
            }
        });
        jPanel1.add(btnAgregarSprints, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 140, 170, 40));

        jLabel20.setFont(new java.awt.Font("Calibri", 1, 13)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(0, 0, 0));
        jLabel20.setText("Nombre");
        jPanel1.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 60, 20));

        jLabel22.setFont(new java.awt.Font("Calibri", 1, 13)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(0, 0, 0));
        jLabel22.setText("Descripción corta");
        jPanel1.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 100, 110, 20));

        jLabel24.setFont(new java.awt.Font("Calibri", 1, 13)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(0, 0, 0));
        jLabel24.setText("Estado");
        jPanel1.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, 60, 20));
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 160, -1, 30));

        cmbEstado.setBackground(new java.awt.Color(255, 255, 255));
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pendiente", "En progreso", "Finalizada" }));
        cmbEstado.setBorder(null);
        jPanel1.add(cmbEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 190, 120, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 640, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 330, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtDescripcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDescripcionActionPerformed

    }//GEN-LAST:event_txtDescripcionActionPerformed

    private void txtDescripcionKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDescripcionKeyTyped

    }//GEN-LAST:event_txtDescripcionKeyTyped

    private void btnAgregarSprintsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAgregarSprintsMouseEntered
        btnAgregarSprints.setBackground(new Color(255, 102, 102));
    }//GEN-LAST:event_btnAgregarSprintsMouseEntered

    private void btnAgregarSprintsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAgregarSprintsMouseExited
        btnAgregarSprints.setBackground(new Color(255, 153, 153));
    }//GEN-LAST:event_btnAgregarSprintsMouseExited

    private void btnAgregarSprintsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarSprintsActionPerformed
        try {
            
            if (servicio.obtenerSprints(t).size() == 4) {
                JOptionPane.showMessageDialog(this, "No se pueden agregar más de 4 sprints por tarea. ", "Adevertencia", JOptionPane.INFORMATION_MESSAGE);
                AgregarSprintsTarea agregar = new AgregarSprintsTarea(servicioTarea, servicio);
                agregar.setVisible(true);
                agregar.setLocation(585, 180);
                dispose();
                return;
            }


            String nombre = txtNombre.getText();
            String descripcion = txtDescripcion.getText();
            String estado = cmbEstado.getSelectedItem().toString();
            String duracion = cmbDuracion.getSelectedItem().toString();

            if (nombre.isEmpty() || descripcion.isEmpty() || estado.isEmpty() || duracion.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos para agregar una tarea", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Sprints sprint = new Sprints(nombre, descripcion, estado, duracion);

            servicio.agregarSprintATarea(t, sprint);

            JOptionPane.showMessageDialog(this, "Sprint agregado correctamente a la tarea: " + t.getNombre(), "Éxito", JOptionPane.INFORMATION_MESSAGE);

            System.out.println("" + servicio.obtenerSprints(t).size());

            txtNombre.setText("");
            txtDescripcion.setText("");

            int opcion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea agregar otro sprint (maximo 4)?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            
            if (!servicio.obtenerSprints(t).isEmpty()) {
                if (opcion == JOptionPane.YES_OPTION) {
                    return;
                } else {
                    AgregarSprintsTarea agregar = new AgregarSprintsTarea(servicioTarea, servicio);
                    agregar.setVisible(true);
                    agregar.setLocation(585, 180);
                    dispose();
                }
            } else {
                AgregarSprintsTarea agregar = new AgregarSprintsTarea(servicioTarea, servicio);
                agregar.setVisible(true);
                agregar.setLocation(585, 180);
                dispose();
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al agregar sprint");
        }
    }//GEN-LAST:event_btnAgregarSprintsActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarSprints;
    private javax.swing.JComboBox<String> cmbDuracion;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}

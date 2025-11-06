
package vistaSprints;

import java.awt.Color;
import javax.swing.JOptionPane;
import modelo.Tarea;
import servicios.ServiciosSprints;
import servicios.ServiciosTarea;
import vista.InicioVista;


public class InicioVistaSprints extends javax.swing.JFrame {

    
    private ServiciosSprints servicios = new ServiciosSprints();
    private ServiciosTarea servicio;
    
    public InicioVistaSprints(ServiciosTarea servicio, ServiciosSprints servicios) {
        this.servicios = servicios;
        this.servicio = servicio;
        initComponents();
        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelMenu = new javax.swing.JPanel();
        btnMostrar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnAgregarSprint = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelMenu.setBackground(new java.awt.Color(255, 153, 153));
        jPanelMenu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnMostrar.setBackground(new java.awt.Color(255, 153, 153));
        btnMostrar.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnMostrar.setForeground(new java.awt.Color(0, 0, 0));
        btnMostrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/buscar.png"))); // NOI18N
        btnMostrar.setText("Filtrar Sprint");
        btnMostrar.setBorder(null);
        btnMostrar.setBorderPainted(false);
        btnMostrar.setContentAreaFilled(false);
        btnMostrar.setFocusable(false);
        btnMostrar.setOpaque(true);
        btnMostrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMostrarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMostrarMouseExited(evt);
            }
        });
        btnMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarActionPerformed(evt);
            }
        });
        jPanelMenu.add(btnMostrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(-60, 340, 410, 60));

        btnVolver.setBackground(new java.awt.Color(255, 153, 153));
        btnVolver.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(0, 0, 0));
        btnVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/gestion-de-proyectos.png"))); // NOI18N
        btnVolver.setText("Volver a tareas");
        btnVolver.setBorder(null);
        btnVolver.setBorderPainted(false);
        btnVolver.setContentAreaFilled(false);
        btnVolver.setFocusable(false);
        btnVolver.setOpaque(true);
        btnVolver.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnVolverMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnVolverMouseExited(evt);
            }
        });
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        jPanelMenu.add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(-40, 410, 370, 60));

        btnEliminar.setBackground(new java.awt.Color(255, 153, 153));
        btnEliminar.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(0, 0, 0));
        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/eliminar.png"))); // NOI18N
        btnEliminar.setText("Eliminar Sprint");
        btnEliminar.setBorder(null);
        btnEliminar.setBorderPainted(false);
        btnEliminar.setContentAreaFilled(false);
        btnEliminar.setFocusable(false);
        btnEliminar.setOpaque(true);
        btnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnEliminarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnEliminarMouseExited(evt);
            }
        });
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanelMenu.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(-50, 210, 390, 60));

        btnModificar.setBackground(new java.awt.Color(255, 153, 153));
        btnModificar.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(0, 0, 0));
        btnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/modificar.png"))); // NOI18N
        btnModificar.setText("Modificar Sprint");
        btnModificar.setBorder(null);
        btnModificar.setBorderPainted(false);
        btnModificar.setContentAreaFilled(false);
        btnModificar.setFocusable(false);
        btnModificar.setOpaque(true);
        btnModificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnModificarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnModificarMouseExited(evt);
            }
        });
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        jPanelMenu.add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(-60, 270, 410, 70));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/lista-de-verificacion (1).png"))); // NOI18N
        jPanelMenu.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, 130, 140));

        btnAgregarSprint.setBackground(new java.awt.Color(255, 153, 153));
        btnAgregarSprint.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        btnAgregarSprint.setForeground(new java.awt.Color(0, 0, 0));
        btnAgregarSprint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMG/agregar-tarea.png"))); // NOI18N
        btnAgregarSprint.setText("Agregar Sprint");
        btnAgregarSprint.setBorder(null);
        btnAgregarSprint.setBorderPainted(false);
        btnAgregarSprint.setContentAreaFilled(false);
        btnAgregarSprint.setFocusable(false);
        btnAgregarSprint.setOpaque(true);
        btnAgregarSprint.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnAgregarSprintMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnAgregarSprintMouseExited(evt);
            }
        });
        btnAgregarSprint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarSprintActionPerformed(evt);
            }
        });
        jPanelMenu.add(btnAgregarSprint, new org.netbeans.lib.awtextra.AbsoluteConstraints(-60, 150, 410, 60));

        getContentPane().add(jPanelMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 300, 540));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 840, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 540, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 0, 840, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMostrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMostrarMouseEntered
        btnMostrar.setBackground(new Color(255,204,204));
    }//GEN-LAST:event_btnMostrarMouseEntered

    private void btnMostrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMostrarMouseExited
        btnMostrar.setBackground(new Color(255,153,153));
    }//GEN-LAST:event_btnMostrarMouseExited

    private void btnMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarActionPerformed
        
    }//GEN-LAST:event_btnMostrarActionPerformed

    private void btnVolverMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnVolverMouseEntered
        btnVolver.setBackground(new Color(255,204,204));
    }//GEN-LAST:event_btnVolverMouseEntered

    private void btnVolverMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnVolverMouseExited
        btnVolver.setBackground(new Color(255,153,153));
    }//GEN-LAST:event_btnVolverMouseExited

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        InicioVista inicio = new InicioVista();
        inicio.setVisible(true);
        inicio.setLocationRelativeTo(null);
        dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnEliminarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseEntered
        btnEliminar.setBackground(new Color(255,204,204));
    }//GEN-LAST:event_btnEliminarMouseEntered

    private void btnEliminarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseExited
        btnEliminar.setBackground(new Color(255,153,153));
    }//GEN-LAST:event_btnEliminarMouseExited

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (servicio.getTareas().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay tareas agregadas");
            return;
        }
        
        EliminarSprintsTarea eliminar = new EliminarSprintsTarea(servicio, servicios);
        eliminar.setVisible(true);
        eliminar.setLocation(585, 180);
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnModificarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnModificarMouseEntered
        btnModificar.setBackground(new Color(255,204,204));
    }//GEN-LAST:event_btnModificarMouseEntered

    private void btnModificarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnModificarMouseExited
        btnModificar.setBackground(new Color(255,153,153));
    }//GEN-LAST:event_btnModificarMouseExited

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        ModificarSprintsTarea modificar = new ModificarSprintsTarea(servicio, servicios);
        modificar.setVisible(true);
        modificar.setLocation(585, 180);
        
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnAgregarSprintMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAgregarSprintMouseEntered
        btnAgregarSprint.setBackground(new Color(255,204,204));
    }//GEN-LAST:event_btnAgregarSprintMouseEntered

    private void btnAgregarSprintMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAgregarSprintMouseExited
        btnAgregarSprint.setBackground(new Color(255,153,153));
    }//GEN-LAST:event_btnAgregarSprintMouseExited

    private void btnAgregarSprintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarSprintActionPerformed
        if (servicio.getTareas().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay tareas agregadas");
            return;
        }

        AgregarSprintsTarea agregar = new AgregarSprintsTarea(servicio, servicios);
        agregar.setVisible(true);
        agregar.setLocation(585, 180);
    }//GEN-LAST:event_btnAgregarSprintActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarSprint;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnMostrar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelMenu;
    // End of variables declaration//GEN-END:variables
}

package jsg.vista;

import javax.swing.*;
import java.awt.*;
import jsg.controlador.UsuarioController;
import jsg.controlador.TareaController;

public class FrmHomeAdministrador extends javax.swing.JFrame {
private UsuarioController usuarioController;
    private TareaController tareaController;
    
    
    public FrmHomeAdministrador() {
       initComponents();
        usuarioController = new UsuarioController();
        tareaController = new TareaController();
        setLocationRelativeTo(null); 

    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnCerrarSesion = new javax.swing.JButton();
        btnRegistrarEmpleado = new javax.swing.JButton();
        btnVerEmpleados = new javax.swing.JButton();
        btnAsignarTareas = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 255));
        jLabel2.setText("PANEL ADMINISTRADOR");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/jsg/galeria/login11.png"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 230, -1));

        btnCerrarSesion.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnCerrarSesion.setText("SALIR");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });
        getContentPane().add(btnCerrarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 490, 130, 60));

        btnRegistrarEmpleado.setText("REGISTRAR EMPLEADO");
        btnRegistrarEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarEmpleadoActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegistrarEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 70, 260, 50));

        btnVerEmpleados.setText("VER EMPLEADOS");
        btnVerEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerEmpleadosActionPerformed(evt);
            }
        });
        getContentPane().add(btnVerEmpleados, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 310, 260, 50));

        btnAsignarTareas.setText("ASIGNAR TAREAS");
        btnAsignarTareas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignarTareasActionPerformed(evt);
            }
        });
        getContentPane().add(btnAsignarTareas, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 190, 250, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/jsg/galeria/fondo1515.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAsignarTareasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignarTareasActionPerformed
         
        FrmTarea frmTarea = new FrmTarea();
        frmTarea.setVisible(true);
        frmTarea.setLocationRelativeTo(this);
    }//GEN-LAST:event_btnAsignarTareasActionPerformed

    private void btnRegistrarEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarEmpleadoActionPerformed
        FrmRegistrar frmRegistrar = new FrmRegistrar();
        frmRegistrar.setVisible(true);
        frmRegistrar.setLocationRelativeTo(this);
    }//GEN-LAST:event_btnRegistrarEmpleadoActionPerformed

    private void btnVerEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerEmpleadosActionPerformed
        mostrarListaEmpleados();

    }//GEN-LAST:event_btnVerEmpleadosActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        cerrarSesion();
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

  private void mostrarListaEmpleados() {
        try {
            java.util.List<jsg.modelo.Usuario> empleados = usuarioController.obtenerTodosLosEmpleados();
            
            if (empleados.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "No hay empleados registrados.", 
                    "Información", 
                    JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
           
            JDialog dialog = new JDialog(this, "Lista de Empleados Registrados", true);
            dialog.setLayout(new BorderLayout());
            dialog.setSize(500, 300);
            dialog.setLocationRelativeTo(this);
            
            
            String[] columnNames = {"ID", "Usuario", "Fecha Registro"};
            Object[][] data = new Object[empleados.size()][3];
            
            for (int i = 0; i < empleados.size(); i++) {
                jsg.modelo.Usuario emp = empleados.get(i);
                data[i][0] = emp.getIdUsuario();
                data[i][1] = emp.getUser();
                data[i][2] = emp.getFechaRegistro();
            }
            
            JTable table = new JTable(data, columnNames);
            JScrollPane scrollPane = new JScrollPane(table);
            
            // Botón cerrar
            JButton btnCerrar = new JButton("Cerrar");
            btnCerrar.addActionListener(e -> dialog.dispose());
            
            JPanel panelBoton = new JPanel();
            panelBoton.add(btnCerrar);
            
            dialog.add(scrollPane, BorderLayout.CENTER);
            dialog.add(panelBoton, BorderLayout.SOUTH);
            dialog.setVisible(true);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al cargar empleados: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    
    private void cerrarSesion() {
        int respuesta = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro que desea cerrar sesión?", 
            "Confirmar Cierre de Sesión", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (respuesta == JOptionPane.YES_OPTION) {
            this.dispose(); 
            new FrmLogin().setVisible(true); 
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAsignarTareas;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnRegistrarEmpleado;
    private javax.swing.JButton btnVerEmpleados;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    // End of variables declaration//GEN-END:variables
}

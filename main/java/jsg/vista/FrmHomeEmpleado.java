package jsg.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import jsg.controlador.TareaController;
import jsg.modelo.Tarea;
import java.util.List;
public class FrmHomeEmpleado extends javax.swing.JFrame {

    
     
    private TareaController tareaController;
    private int idEmpleado; // Guardaremos el ID del empleado logueado
    private DefaultTableModel modeloTabla;
    

    public FrmHomeEmpleado() {
        initComponents();
        tareaController = new TareaController();
        modeloTabla = (DefaultTableModel) tblTareas.getModel();
        setLocationRelativeTo(null);
    }
    
    
    public FrmHomeEmpleado(int idEmpleado) {
        initComponents();
        this.idEmpleado = idEmpleado; // Aquí asignas el parámetro al campo
        tareaController = new TareaController();
        modeloTabla = (DefaultTableModel) tblTareas.getModel();
        cargarTareas(); // Cargar las tareas cuando tenemos el ID
        setLocationRelativeTo(null);
    }
     private void cargarTareas() {
        try {
            List<Tarea> tareas = tareaController.obtenerTareasPorEmpleado(idEmpleado);
            modeloTabla.setRowCount(0); // Limpiar la tabla

            for (Tarea tarea : tareas) {
                Object[] fila = {
                    tarea.getIdTarea(),
                    tarea.getTitulo(),
                    tarea.getDescripcion(),
                    tarea.getEstado(),
                    tarea.getFechaAsignacion()
                };
                modeloTabla.addRow(fila);
            }

            if (tareas.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "No tienes tareas asignadas.", 
                    "Información", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al cargar tareas: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }



    
    
    
    
    
    
    
    
    
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblT = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTareas = new javax.swing.JTable();
        lblTitulo = new javax.swing.JLabel();
        btnActualizar = new javax.swing.JButton();
        btnCompletar = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblT.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        lblT.setForeground(new java.awt.Color(51, 0, 255));
        lblT.setText("PANEL EMPLEADO");
        getContentPane().add(lblT, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 10, -1, -1));

        tblTareas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID USUARIO", "Titulo", "Descripcion", "Estado", "Fecha Asignacion"
            }
        ));
        jScrollPane1.setViewportView(tblTareas);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, 790, -1));

        lblTitulo.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(153, 0, 255));
        lblTitulo.setText("ACTIVIDADES");
        getContentPane().add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 80, -1, -1));

        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        getContentPane().add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 570, 130, 40));

        btnCompletar.setText("COMPLETAR");
        btnCompletar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCompletarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCompletar, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 570, 140, 40));

        btnCerrarSesion.setText("CERRAR SESION");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });
        getContentPane().add(btnCerrarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 574, 160, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/jsg/galeria/fondo1515.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 640));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCompletarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompletarActionPerformed
         int filaSeleccionada = tblTareas.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, seleccione una tarea para marcar como completada.", 
                "Advertencia", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Obtener el ID de la tarea seleccionada
        int idTarea = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
        String estadoActual = (String) modeloTabla.getValueAt(filaSeleccionada, 3);

        // Verificar que la tarea no esté ya completada
        if ("Completada".equals(estadoActual)) {
            JOptionPane.showMessageDialog(this, 
                "La tarea seleccionada ya está completada.", 
                "Información", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Pedir comentario al empleado
        String comentario = JOptionPane.showInputDialog(this, 
            "Ingrese un comentario sobre la tarea:", 
            "Comentario", 
            JOptionPane.QUESTION_MESSAGE);

        if (comentario == null) {
            return; // El usuario canceló
        }

        comentario = comentario.trim();
        if (comentario.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Debe ingresar un comentario.", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Marcar tarea como completada
            boolean exito = tareaController.completarTarea(idTarea, comentario);

            if (exito) {
                JOptionPane.showMessageDialog(this, 
                    "Tarea marcada como completada.", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
                cargarTareas(); // Recargar la tabla
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Error al completar la tarea.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al completar tarea: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
                                      
    }//GEN-LAST:event_btnCompletarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        cargarTareas();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
           int respuesta = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro que desea cerrar sesión?", 
            "Confirmar Cierre de Sesión", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {
            this.dispose();
            new FrmLogin().setVisible(true);
        }
    }//GEN-LAST:event_btnCerrarSesionActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnCompletar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblT;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblTareas;
    // End of variables declaration//GEN-END:variables
}

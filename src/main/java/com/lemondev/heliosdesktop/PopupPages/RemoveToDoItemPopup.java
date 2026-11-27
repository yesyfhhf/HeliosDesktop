package com.lemondev.heliosdesktop.PopupPages;

import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;
import static com.lemondev.heliosdesktop.HeliosDesktop.addItemToList;
import static com.lemondev.heliosdesktop.HeliosDesktop.model;
import static com.lemondev.heliosdesktop.HeliosDesktop.removeSelectedItem;
import static com.lemondev.heliosdesktop.HeliosDesktop.toDoItems;
import static com.lemondev.heliosdesktop.HeliosDesktop.toDoListItem;
import static com.lemondev.heliosdesktop.HeliosDesktop.todomanage;
import com.lemondev.heliosdesktop.Objects.ToDoListItem;

public class RemoveToDoItemPopup extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RemoveToDoItemPopup.class.getName());

    public RemoveToDoItemPopup() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        removeButton = new javax.swing.JButton();
        removeField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        removeButton.setText("Remove");
        removeButton.addActionListener(this::removeButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(removeField, javax.swing.GroupLayout.DEFAULT_SIZE, 303, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(removeButton)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(removeButton)
                    .addComponent(removeField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void removeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeButtonActionPerformed
    for (int i = 0; i < toDoItems.size(); i++) {
        if (toDoItems.get(i).getTask().equalsIgnoreCase(removeField.getText())) {
            toDoItems.remove(i);
            model.remove(i);
            todomanage.save();
            dispose();
            break;
        }
    }

    }//GEN-LAST:event_removeButtonActionPerformed


    public static void main(String args[]) {
        FlatCarbonIJTheme.setup();
        
        java.awt.EventQueue.invokeLater(() -> new RemoveToDoItemPopup().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton removeButton;
    private javax.swing.JTextField removeField;
    // End of variables declaration//GEN-END:variables
}

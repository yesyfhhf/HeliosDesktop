
package com.lemondev.heliosdesktop.Pages;

import org.fife.ui.rsyntaxtextarea.SyntaxConstants;
import org.fife.ui.rsyntaxtextarea.*;
import javax.swing.JFrame;
import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;


public class CodeEditor extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CodeEditor.class.getName());


    public CodeEditor() {
        initComponents();
        
        codeEditorArea.setCodeFoldingEnabled(true);
        codeEditorArea.setAntiAliasingEnabled(true);
        
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        codeEditorArea = new org.fife.ui.rsyntaxtextarea.RSyntaxTextArea();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        langMenu = new javax.swing.JMenu();
        pythonItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        codeEditorArea.setBackground(new java.awt.Color(51, 51, 51));
        codeEditorArea.setColumns(20);
        codeEditorArea.setForeground(new java.awt.Color(255, 255, 255));
        codeEditorArea.setRows(5);
        codeEditorArea.setCurrentLineHighlightColor(new java.awt.Color(204, 204, 255));
        jScrollPane2.setViewportView(codeEditorArea);

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        langMenu.setText("Languages");

        pythonItem.setText("Python");
        pythonItem.addActionListener(this::pythonItemActionPerformed);
        langMenu.add(pythonItem);

        jMenuBar1.add(langMenu);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1128, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 617, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pythonItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pythonItemActionPerformed
        codeEditorArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_PYTHON);
    }//GEN-LAST:event_pythonItemActionPerformed
    

    public static void main(String args[]) {
        FlatCarbonIJTheme.setup();
        java.awt.EventQueue.invokeLater(() -> new CodeEditor().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private org.fife.ui.rsyntaxtextarea.RSyntaxTextArea codeEditorArea;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JMenu langMenu;
    private javax.swing.JMenuItem pythonItem;
    // End of variables declaration//GEN-END:variables
}

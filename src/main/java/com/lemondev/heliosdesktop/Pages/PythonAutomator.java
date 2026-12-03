package com.lemondev.heliosdesktop.Pages;

import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;
import com.lemondev.heliosdesktop.Services.AutomationManager;
import java.io.IOException;
import java.util.HashSet;
import org.fife.ui.rsyntaxtextarea.SyntaxConstants;

public class PythonAutomator extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PythonAutomator.class.getName());
    
    public static AutomationManager manager = new AutomationManager();

    
    public PythonAutomator() {
        initComponents();
        pythonEditor.setCodeFoldingEnabled(true);
        pythonEditor.setAntiAliasingEnabled(true);
        pythonEditor.setHighlightCurrentLine(true);
        pythonEditor.setBracketMatchingEnabled(true);
        pythonEditor.setPaintTabLines(true);
        pythonEditor.setLineWrap(false);
        pythonEditor.setTabsEmulated(true);
        pythonEditor.setTabSize(4);
        pythonEditor.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_PYTHON);
        
        
        manager.load();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        pythonEditor = new org.fife.ui.rsyntaxtextarea.RSyntaxTextArea();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        saveItem = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        runItem = new javax.swing.JMenuItem();
        exitItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jScrollPane1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane1.setFont(new java.awt.Font("Monospaced", 0, 13)); // NOI18N
        jScrollPane1.setOpaque(false);

        pythonEditor.setBackground(new java.awt.Color(23, 32, 48));
        pythonEditor.setColumns(20);
        pythonEditor.setForeground(new java.awt.Color(232, 232, 232));
        pythonEditor.setRows(5);
        pythonEditor.setCurrentLineHighlightColor(new java.awt.Color(32, 43, 61));
        jScrollPane1.setViewportView(pythonEditor);

        jMenu1.setText("File");

        saveItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        saveItem.setText("Save");
        saveItem.addActionListener(this::saveItemActionPerformed);
        jMenu1.add(saveItem);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Run");

        runItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_K, java.awt.event.InputEvent.ALT_DOWN_MASK | java.awt.event.InputEvent.CTRL_DOWN_MASK));
        runItem.setText("Run Program");
        runItem.addActionListener(this::runItemActionPerformed);
        jMenu2.add(runItem);

        exitItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_SEMICOLON, java.awt.event.InputEvent.ALT_DOWN_MASK | java.awt.event.InputEvent.CTRL_DOWN_MASK));
        exitItem.setText("Exit Program");
        exitItem.addActionListener(this::exitItemActionPerformed);
        jMenu2.add(exitItem);

        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 902, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void exitItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitItemActionPerformed
        manager.stopAutomator();
    }//GEN-LAST:event_exitItemActionPerformed

    private void saveItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveItemActionPerformed
        manager.save();
    }//GEN-LAST:event_saveItemActionPerformed

    private void runItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_runItemActionPerformed
        try {
            System.out.println("Run button clicked");
            manager.runAutomator();
            System.out.println("Returned from runAutomator");
        } catch (IOException ex) {
            System.getLogger(PythonAutomator.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_runItemActionPerformed

   
    public static void main(String args[]) {
        FlatCarbonIJTheme.setup();
        
        
        java.awt.EventQueue.invokeLater(() -> new PythonAutomator().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem exitItem;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    public static org.fife.ui.rsyntaxtextarea.RSyntaxTextArea pythonEditor;
    private javax.swing.JMenuItem runItem;
    private javax.swing.JMenuItem saveItem;
    // End of variables declaration//GEN-END:variables
}

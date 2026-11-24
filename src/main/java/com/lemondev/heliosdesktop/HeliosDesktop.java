
package com.lemondev.heliosdesktop;

import com.lemondev.heliosdesktop.Pages.CodeEditor;
import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;
import com.lemondev.heliosdesktop.Pages.CommandPallete;
import com.lemondev.heliosdesktop.Runnables.ClockRunnable;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class HeliosDesktop extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HeliosDesktop.class.getName());
    
    private static LocalTime currentTime = LocalTime.now();


    public HeliosDesktop() {
        initComponents();
        
        ClockRunnable clockRunny = new ClockRunnable();
        Thread clockThread = new Thread(clockRunny);
        clockThread.start();
        try {
            initComponents();
            
            

            
        try (InputStream is = getClass().getResourceAsStream("/icon.png")) {
            if (is != null) {
                    Image img = ImageIO.read(is);
                    setIconImage(img);
                } else {
                    System.err.println("Could not find /icon.png in resources!");
                }
            }
        } catch (IOException ex) {
            System.getLogger(HeliosDesktop.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }



    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        calendarPanel1 = new se.alipsa.datepicker.CalendarPanel();
        clockPanel = new javax.swing.JPanel();
        timeLabel = new javax.swing.JLabel();
        menuBar = new javax.swing.JMenuBar();
        fileMenu = new javax.swing.JMenu();
        editMenu = new javax.swing.JMenu();
        toolMenu = new javax.swing.JMenu();
        viewMenu = new javax.swing.JMenu();
        pagesMenu = new javax.swing.JMenu();
        codeEditor = new javax.swing.JMenuItem();
        commandPallete = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        calendarPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));

        clockPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));

        timeLabel.setFont(new java.awt.Font("MesloLGLDZ Nerd Font Propo", 0, 18)); // NOI18N
        timeLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        timeLabel.setText("00:00");

        javax.swing.GroupLayout clockPanelLayout = new javax.swing.GroupLayout(clockPanel);
        clockPanel.setLayout(clockPanelLayout);
        clockPanelLayout.setHorizontalGroup(
            clockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clockPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(timeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 168, Short.MAX_VALUE)
                .addContainerGap())
        );
        clockPanelLayout.setVerticalGroup(
            clockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clockPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(timeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                .addContainerGap())
        );

        fileMenu.setText("File");
        menuBar.add(fileMenu);

        editMenu.setText("Edit");
        menuBar.add(editMenu);

        toolMenu.setText("Tools");
        menuBar.add(toolMenu);

        viewMenu.setText("View");
        menuBar.add(viewMenu);

        pagesMenu.setText("Pages");

        codeEditor.setText("Code Editor");
        codeEditor.addActionListener(this::codeEditorActionPerformed);
        pagesMenu.add(codeEditor);

        commandPallete.setText("Command Pallete");
        commandPallete.addActionListener(this::commandPalleteActionPerformed);
        pagesMenu.add(commandPallete);

        menuBar.add(pagesMenu);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(clockPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 508, Short.MAX_VALUE)
                .addComponent(calendarPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(clockPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(calendarPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(351, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void codeEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codeEditorActionPerformed
        new CodeEditor().setVisible(true);
    }//GEN-LAST:event_codeEditorActionPerformed

    private void commandPalleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_commandPalleteActionPerformed
        new CommandPallete().setVisible(true);
    }//GEN-LAST:event_commandPalleteActionPerformed

    public static void main(String args[]) {
        
        FlatCarbonIJTheme.setup();
        
        java.awt.EventQueue.invokeLater(() -> new HeliosDesktop().setVisible(true));
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private se.alipsa.datepicker.CalendarPanel calendarPanel1;
    private javax.swing.JPanel clockPanel;
    private javax.swing.JMenuItem codeEditor;
    private javax.swing.JMenuItem commandPallete;
    private javax.swing.JMenu editMenu;
    private javax.swing.JMenu fileMenu;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu pagesMenu;
    public static javax.swing.JLabel timeLabel;
    private javax.swing.JMenu toolMenu;
    private javax.swing.JMenu viewMenu;
    // End of variables declaration//GEN-END:variables
}

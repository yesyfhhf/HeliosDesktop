
package com.lemondev.heliosdesktop;

import com.lemondev.heliosdesktop.Pages.CodeEditor;
import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;
import com.lemondev.heliosdesktop.Objects.ToDoListItem;
import com.lemondev.heliosdesktop.Pages.CommandPallete;
import com.lemondev.heliosdesktop.Pages.PythonAutomator;
import com.lemondev.heliosdesktop.Pages.SystemInfoPage;
import com.lemondev.heliosdesktop.PopupPages.AddToDoItemPopup;
import com.lemondev.heliosdesktop.PopupPages.RemoveToDoItemPopup;
import com.lemondev.heliosdesktop.Runnables.CPURunnable;
import com.lemondev.heliosdesktop.Runnables.ClockRunnable;
import com.lemondev.heliosdesktop.Runnables.MemoryRunnable;
import com.lemondev.heliosdesktop.Services.ToDoListManager;
import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import java.time.LocalTime;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.ListModel;

public class HeliosDesktop extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HeliosDesktop.class.getName());
    
    private static LocalTime currentTime = LocalTime.now();
    
    public static ArrayList<ToDoListItem> toDoItems = new ArrayList<>();
    
    public static DefaultListModel<ToDoListItem> model = new DefaultListModel<>();
    
    public static ToDoListManager todomanage = new ToDoListManager();


    public HeliosDesktop() throws IOException {
        initComponents();
        
        ClockRunnable clockRunny = new ClockRunnable();
        Thread clockThread = new Thread(clockRunny);
        clockThread.start();
        
        CPURunnable cpuRunny = new CPURunnable();
        Thread cpuThread = new Thread(cpuRunny);
        cpuThread.start();
        
        MemoryRunnable memoryRunny = new MemoryRunnable();
        Thread ramThread = new Thread(memoryRunny);
        ramThread.start();
        
        toDoItems = todomanage.load();
        
        try {
            model.clear();
            
            for (ToDoListItem item : toDoItems)  {
  
              model.addElement(item);
            }

            toDoListItem.setModel(model);
            calendarPanel1.setPreferredSize(new java.awt.Dimension(262, 197));
            jScrollPane1.setPreferredSize(new java.awt.Dimension(258, 130));

            getContentPane().revalidate();
            getContentPane().repaint();calendarPanel1.setPreferredSize(new java.awt.Dimension(262, 197));
            jScrollPane1.setPreferredSize(new java.awt.Dimension(258, 130));

            getContentPane().revalidate();
            getContentPane().repaint();
            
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
        
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                clockThread.interrupt();
                cpuThread.interrupt();
                ramThread.interrupt();
                System.exit(0);
            }
        });
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        calendarPanel1 = new se.alipsa.datepicker.CalendarPanel();
        clockPanel = new javax.swing.JPanel();
        timeLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        loadLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        memoryLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        toDoListItem = new javax.swing.JList<>();
        jLabel3 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        pythonEditButton = new javax.swing.JButton();
        commandPalleteButton = new javax.swing.JButton();
        SystemInfoButton = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jColorChooser2 = new javax.swing.JColorChooser();
        menuBar = new javax.swing.JMenuBar();
        fileMenu = new javax.swing.JMenu();
        newMenu = new javax.swing.JMenu();
        toDoListMenuItem = new javax.swing.JMenuItem();
        removeMenu = new javax.swing.JMenu();
        removeToDoItem = new javax.swing.JMenuItem();
        saveMenu = new javax.swing.JMenu();
        saveMenuItem1 = new javax.swing.JMenuItem();
        editMenu = new javax.swing.JMenu();
        toolMenu = new javax.swing.JMenu();
        viewMenu = new javax.swing.JMenu();
        pagesMenu = new javax.swing.JMenu();
        codeEditor = new javax.swing.JMenuItem();
        commandPallete = new javax.swing.JMenuItem();
        systemInfo = new javax.swing.JMenuItem();
        pythonAuto = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        calendarPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));

        clockPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));

        timeLabel1.setFont(new java.awt.Font("MesloLGLDZ Nerd Font Propo", 0, 18)); // NOI18N
        timeLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        timeLabel1.setText("00:00");

        javax.swing.GroupLayout clockPanelLayout = new javax.swing.GroupLayout(clockPanel);
        clockPanel.setLayout(clockPanelLayout);
        clockPanelLayout.setHorizontalGroup(
            clockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clockPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(timeLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 242, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );
        clockPanelLayout.setVerticalGroup(
            clockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clockPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(timeLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));

        jLabel1.setText("CPU Usage");

        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));

        loadLabel1.setFont(new java.awt.Font("MesloLGLDZ Nerd Font Propo", 0, 18)); // NOI18N
        loadLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        loadLabel1.setText("0%");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addComponent(loadLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(loadLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel2.setText("Ram Usage");

        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));

        memoryLabel.setFont(new java.awt.Font("MesloLGLDZ Nerd Font Propo", 0, 18)); // NOI18N
        memoryLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        memoryLabel.setText("xx/xx");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addComponent(memoryLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 244, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(memoryLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 61, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        toDoListItem.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));
        toDoListItem.setFont(toDoListItem.getFont().deriveFont(toDoListItem.getFont().getSize()+1f));
        jScrollPane1.setViewportView(toDoListItem);

        jLabel3.setText("To Do List");

        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));

        pythonEditButton.setFont(new java.awt.Font("Hack", 0, 10)); // NOI18N
        pythonEditButton.setText("</> Python Automator");
        pythonEditButton.addActionListener(this::pythonEditButtonActionPerformed);

        commandPalleteButton.setFont(new java.awt.Font("Hack", 0, 10)); // NOI18N
        commandPalleteButton.setText(">_ Command Pallete");
        commandPalleteButton.addActionListener(this::commandPalleteButtonActionPerformed);

        SystemInfoButton.setFont(new java.awt.Font("Hack", 0, 10)); // NOI18N
        SystemInfoButton.setText("[>_] System Info");
        SystemInfoButton.addActionListener(this::SystemInfoButtonActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pythonEditButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(commandPalleteButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 179, Short.MAX_VALUE)
                    .addComponent(SystemInfoButton, javax.swing.GroupLayout.DEFAULT_SIZE, 179, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pythonEditButton, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(commandPalleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SystemInfoButton, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
                .addContainerGap())
        );

        jColorChooser2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(2, 99, 84), 1, true));
        jScrollPane2.setViewportView(jColorChooser2);

        fileMenu.setText("File");

        newMenu.setText("New");

        toDoListMenuItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        toDoListMenuItem.setText("To do List Item");
        toDoListMenuItem.addActionListener(this::toDoListMenuItemActionPerformed);
        newMenu.add(toDoListMenuItem);

        fileMenu.add(newMenu);

        removeMenu.setText("Remove");

        removeToDoItem.setText("To Do List Item");
        removeToDoItem.addActionListener(this::removeToDoItemActionPerformed);
        removeMenu.add(removeToDoItem);

        fileMenu.add(removeMenu);

        saveMenu.setText("Save");

        saveMenuItem1.setText("Save To Do List");
        saveMenuItem1.addActionListener(this::saveMenuItem1ActionPerformed);
        saveMenu.add(saveMenuItem1);

        fileMenu.add(saveMenu);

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

        systemInfo.setText("System Information");
        systemInfo.addActionListener(this::systemInfoActionPerformed);
        pagesMenu.add(systemInfo);

        pythonAuto.setText("Python Automator");
        pythonAuto.addActionListener(this::pythonAutoActionPerformed);
        pagesMenu.add(pythonAuto);

        menuBar.add(pagesMenu);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 658, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(clockPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(calendarPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(57, 57, 57)
                        .addComponent(jLabel3)
                        .addGap(2, 2, 2)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(clockPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(calendarPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void codeEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codeEditorActionPerformed
        new CodeEditor().setVisible(true);
    }//GEN-LAST:event_codeEditorActionPerformed

    private void commandPalleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_commandPalleteActionPerformed
        new CommandPallete().setVisible(true);
    }//GEN-LAST:event_commandPalleteActionPerformed

    private void systemInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_systemInfoActionPerformed
        new SystemInfoPage().setVisible(true);
    }//GEN-LAST:event_systemInfoActionPerformed

    private void toDoListMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_toDoListMenuItemActionPerformed
        new AddToDoItemPopup().setVisible(true);
    }//GEN-LAST:event_toDoListMenuItemActionPerformed

    private void saveMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveMenuItem1ActionPerformed
        todomanage.save();
    }//GEN-LAST:event_saveMenuItem1ActionPerformed

    private void removeToDoItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeToDoItemActionPerformed
        new RemoveToDoItemPopup().setVisible(true);
    }//GEN-LAST:event_removeToDoItemActionPerformed

    private void pythonAutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pythonAutoActionPerformed
        new PythonAutomator().setVisible(true);
    }//GEN-LAST:event_pythonAutoActionPerformed

    private void pythonEditButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pythonEditButtonActionPerformed
        new PythonAutomator().setVisible(true);
    }//GEN-LAST:event_pythonEditButtonActionPerformed

    private void commandPalleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_commandPalleteButtonActionPerformed
        new CommandPallete().setVisible(true);
    }//GEN-LAST:event_commandPalleteButtonActionPerformed

    private void SystemInfoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SystemInfoButtonActionPerformed
        new SystemInfoPage().setVisible(true);
    }//GEN-LAST:event_SystemInfoButtonActionPerformed

    public static void addItemToList() {       
        ToDoListItem latestItem = toDoItems.get(toDoItems.size() - 1);
        model.addElement(latestItem);
    }
    
    public static void removeSelectedItem(JList<ToDoListItem> list) {
        int selectedIndex = list.getSelectedIndex();
        if (selectedIndex != -1) {
            model.remove(selectedIndex);
            if (selectedIndex < toDoItems.size()) {
                toDoItems.remove(selectedIndex);
            }
        }
    }
    
    public static void main(String args[]) {
        
        FlatCarbonIJTheme.setup();
        
        java.awt.EventQueue.invokeLater(() -> {
            try {
                new HeliosDesktop().setVisible(true);
            } catch (IOException ex) {
                System.getLogger(HeliosDesktop.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
        
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton SystemInfoButton;
    private se.alipsa.datepicker.CalendarPanel calendarPanel1;
    private javax.swing.JPanel clockPanel;
    private javax.swing.JMenuItem codeEditor;
    private javax.swing.JMenuItem commandPallete;
    private javax.swing.JButton commandPalleteButton;
    private javax.swing.JMenu editMenu;
    private javax.swing.JMenu fileMenu;
    private javax.swing.JColorChooser jColorChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    public static javax.swing.JLabel loadLabel1;
    public static javax.swing.JLabel memoryLabel;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu newMenu;
    private javax.swing.JMenu pagesMenu;
    private javax.swing.JMenuItem pythonAuto;
    private javax.swing.JButton pythonEditButton;
    private javax.swing.JMenu removeMenu;
    private javax.swing.JMenuItem removeToDoItem;
    private javax.swing.JMenu saveMenu;
    private javax.swing.JMenuItem saveMenuItem1;
    private javax.swing.JMenuItem systemInfo;
    public static javax.swing.JLabel timeLabel1;
    public static javax.swing.JList<ToDoListItem> toDoListItem;
    private javax.swing.JMenuItem toDoListMenuItem;
    private javax.swing.JMenu toolMenu;
    private javax.swing.JMenu viewMenu;
    // End of variables declaration//GEN-END:variables
}

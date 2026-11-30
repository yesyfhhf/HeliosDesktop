package com.lemondev.heliosdesktop.Services;

import static com.lemondev.heliosdesktop.Pages.PythonAutomator.manager;
import static com.lemondev.heliosdesktop.Pages.PythonAutomator.pythonEditor;
import com.lemondev.heliosdesktop.PopupPages.ConsolePopup;
import static com.lemondev.heliosdesktop.PopupPages.ConsolePopup.consoleText;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import javax.swing.SwingUtilities;


public class AutomationManager {
   
    public static Process process;
    
    public void save() {
       String home = System.getProperty("user.home");
       
       File heliosDirectory = new File(home, ".helios");
       File pythonFile = new File(heliosDirectory, "auto.py");
       
       if (!heliosDirectory.exists() && !heliosDirectory.mkdir()) {
           return;
       }
       
       try (FileWriter writer = new FileWriter(pythonFile)) {
           writer.write(pythonEditor.getText());
       } catch (IOException ex) {
           System.getLogger(AutomationManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
       }
   }
   
   public void load() {
       String home = System.getProperty("user.home");
       
       File heliosDirectory = new File(home, ".helios");
       File pythonFile = new File(heliosDirectory, "auto.py");
       
       if (!pythonFile.exists()) {
           pythonEditor.setText("");
           return;
       }
       
       try {
           String content = Files.readString(pythonFile.toPath());
           pythonEditor.setText(content);
       } catch (FileNotFoundException ex) {
           System.getLogger(AutomationManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
       } catch (IOException ex) {
           System.getLogger(AutomationManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
       }
   }
   
   public void runAutomator() throws IOException {
       manager.save();
       String home = System.getProperty("user.home");
       
       File heliosDirectory = new File(home, ".helios");
       File pythonFile = new File(heliosDirectory, "auto.py");
       
       if(!pythonFile.exists()) {
           System.err.println("Python file not existing");
           return;
       }
       
       ProcessBuilder builder = new ProcessBuilder(
        "python3",
        "auto.py"   
       );
       
       builder.directory(heliosDirectory);
       
       builder.redirectErrorStream(true);
       process = builder.start();
       new ConsolePopup().setVisible(true);
       InputStream output = process.getInputStream();
       
       BufferedReader reader = new BufferedReader(new InputStreamReader(output));
       
       String line;
       
        while ((line = reader.readLine()) != null) {
            String outputLine = line;
            SwingUtilities.invokeLater(() ->
                consoleText.append(outputLine + "\n")
            );
        }
       
       System.out.println("Process executed...");
   }
   
   public void stopAutomator() {
       if (!process.isAlive()) {
           System.err.println("Process isn't running!");
           return;
       }
       else if (process.isAlive()) {
           process.destroy();
       }   
   }
}

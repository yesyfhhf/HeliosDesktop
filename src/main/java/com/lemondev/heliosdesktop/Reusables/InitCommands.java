package com.lemondev.heliosdesktop.Reusables;

import com.lemondev.heliosdesktop.Objects.LinuxCommand;
import java.util.ArrayList;
import java.util.List;

public class InitCommands {
    
    public static final List<LinuxCommand> commands = new ArrayList<>();
    
    public static void initializeCommands() {
        commands.clear();
        commands.add(new LinuxCommand("Update System", "sudo pacman -Syu", "Updates packages with their repos."));
        commands.add(new LinuxCommand("Install Package", "sudo pacman -S name", "Installs a selected package"));
        commands.add(new LinuxCommand("Remove Package", "sudo pacman -R name", "Removes a selected package"));
        commands.add(new LinuxCommand("List Installed packages", "pacman -Q", "Lists installed pacman packages"));
        
    }
    
    
}

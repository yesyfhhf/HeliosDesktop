package com.lemondev.heliosdesktop.Objects;

public class LinuxCommand {
    private final String name;
    private final String command;
    private final String description;

    public LinuxCommand(String name, String command, String description) {
        this.name = name;
        this.command = command;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getCommand() {
        return command;
    }

    public String getDescription() {
        return description;
    }
    
    
    
    @Override
    public String toString() {
        return name + " - " + description + " - " + command;
    }
}
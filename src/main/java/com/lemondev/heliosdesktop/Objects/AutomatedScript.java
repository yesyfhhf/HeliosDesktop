package com.lemondev.heliosdesktop.Objects;

public class AutomatedScript {
    public String name;
    public String script;

    public String getName() {
        return name;
    }

    public String getScript() {
        return script;
    }
    
    public AutomatedScript(String name, String script) {
        this.name = name;
        this.script = script;
    }
}

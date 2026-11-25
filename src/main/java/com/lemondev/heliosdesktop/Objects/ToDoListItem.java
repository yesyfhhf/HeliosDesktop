package com.lemondev.heliosdesktop.Objects;

import java.io.Serializable;

public class ToDoListItem implements Serializable {
    
    public String task;

    public String getTask() {
        return task;
    }
    
    public ToDoListItem(String task) {
        this.task = task;
    }
    
    @Override
    public String toString() {
        
        return task;
        
    }
}

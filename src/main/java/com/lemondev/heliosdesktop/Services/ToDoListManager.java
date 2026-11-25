package com.lemondev.heliosdesktop.Services;

import com.google.gson.Gson;
import static com.lemondev.heliosdesktop.HeliosDesktop.toDoItems;
import com.lemondev.heliosdesktop.Objects.ToDoListItem;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class ToDoListManager {
    public void save() {
        Gson gson = new Gson();
        
        String json = gson.toJson(toDoItems);
        String home = System.getProperty("user.home");

        File heliosDirectory = new File(home, ".helios");
        File todoFile = new File(heliosDirectory, "todo.json");
        
        if (!heliosDirectory.exists() && !heliosDirectory.mkdir()) {
            return;
        }
        
        try (FileWriter writer = new FileWriter(todoFile)) {
            writer.write(json);
        } catch (IOException ex) {
            System.getLogger(ToDoListManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public ArrayList<ToDoListItem> load() throws IOException {
        
        Gson gson = new Gson();
        
        String home = System.getProperty("user.home");

        File heliosDirectory = new File(home, ".helios");
        File todoFile = new File(heliosDirectory, "todo.json");
        
        if(!todoFile.exists()) {
            return new ArrayList<>();
        }
        Type listType = new TypeToken<ArrayList<ToDoListItem>>() {}.getType();
        
        
        try (FileReader reader = new FileReader(todoFile)) {
            toDoItems = gson.fromJson(reader, listType);
            return toDoItems;
        } catch (FileNotFoundException ex) {
            System.getLogger(ToDoListManager.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;

    }
}

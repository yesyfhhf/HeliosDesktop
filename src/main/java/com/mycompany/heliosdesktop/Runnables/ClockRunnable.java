/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.heliosdesktop.Runnables;

import static com.mycompany.heliosdesktop.HeliosDesktop.timeLabel;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author lemondev
 */
public class ClockRunnable implements Runnable {

    @Override
    public void run() {
       while (true) {
        LocalTime now = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm");
        String timeString = now.format(formatter);
        
        timeLabel.setText(timeString);
       }
    }
    
}

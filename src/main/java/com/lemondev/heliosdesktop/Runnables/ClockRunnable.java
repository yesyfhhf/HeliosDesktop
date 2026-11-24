/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lemondev.heliosdesktop.Runnables;

import static com.lemondev.heliosdesktop.HeliosDesktop.timeLabel1;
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
        
        timeLabel1.setText(timeString);
       }
    }
    
}

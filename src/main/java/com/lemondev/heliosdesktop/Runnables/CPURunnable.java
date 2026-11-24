package com.lemondev.heliosdesktop.Runnables;

import static com.lemondev.heliosdesktop.HeliosDesktop.loadLabel1;
import oshi.*;
import oshi.hardware.CentralProcessor;

public class CPURunnable implements Runnable {

    
    @Override 
    public void run() {
        while (true) {
            SystemInfo si1 = new SystemInfo();
            CentralProcessor processor = si1.getHardware().getProcessor();

            float cpuLoad = (float) processor.getSystemCpuLoad(1000L);
            float cpuPercentage = cpuLoad * 100;

            loadLabel1.setText(cpuPercentage + "%");
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.getLogger(CPURunnable.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}

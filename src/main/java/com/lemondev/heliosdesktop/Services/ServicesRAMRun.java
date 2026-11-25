package com.lemondev.heliosdesktop.Services;

import oshi.SystemInfo;
import oshi.hardware.GlobalMemory;
import static com.lemondev.heliosdesktop.Pages.SystemInfoPage.*;

public class ServicesRAMRun implements Runnable {
    
    @Override
    public void run() {
        while (true) {
            SystemInfo si4 = new SystemInfo();
            GlobalMemory memory = si4.getHardware().getMemory();

            final long totalBytes = memory.getTotal();
            long availableBytes = memory.getAvailable();
            long usedBytes = totalBytes - availableBytes;
            
            float usedMb = (float) (usedBytes / 1_000_000.0);
            float availableMb = (float) (availableBytes / 1_000_000.0);
            final float totalMb = (float) (totalBytes / 1_000_000.0);
            
            
            float finalPercent = (float) (100.0 * usedMb / totalMb);
            
            memoryText2.setText((int) usedMb + "MB" + "/" + (int) totalMb + "MB");
            memoryBar.setValue((int) finalPercent);
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.getLogger(ServicesRAMRun.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}

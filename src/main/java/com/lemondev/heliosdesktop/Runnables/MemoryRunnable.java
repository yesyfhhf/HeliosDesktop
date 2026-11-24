package com.lemondev.heliosdesktop.Runnables;

import static com.lemondev.heliosdesktop.HeliosDesktop.memoryLabel;
import oshi.SystemInfo;
import oshi.hardware.GlobalMemory;


public class MemoryRunnable implements Runnable {
    @Override
    public void run() {
        while (true) {
          SystemInfo si2 = new SystemInfo();
          GlobalMemory memory = si2.getHardware().getMemory();
          
          long totalBytes = memory.getTotal();
          long availableBytes = memory.getAvailable();
          long usedBytes = totalBytes - availableBytes;
          int usedMb = (int) (usedBytes / 1_000_000.0);
          int totalMb = (int) (totalBytes / 1_000_000.0);
          
          memoryLabel.setText(usedMb + "MB" + "/" + totalMb + "MB");
          
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.getLogger(MemoryRunnable.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
}

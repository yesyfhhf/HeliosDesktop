
package com.lemondev.heliosdesktop.Services;

import static com.lemondev.heliosdesktop.Pages.SystemInfoPage.cpuPercentBar;
import static com.lemondev.heliosdesktop.Pages.SystemInfoPage.cpuPercentText;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;

public class ServicesCPURun implements Runnable {

    @Override
    public void run() {
        while (true) {
            SystemInfo si3 = new SystemInfo();
            CentralProcessor processor = si3.getHardware().getProcessor();
            
            float cpuLoad = (float) processor.getSystemCpuLoad(1000L);
            float cpuPercentage = cpuLoad * 100;
            
            cpuPercentText.setText((int) cpuPercentage + "%");
            cpuPercentBar.setValue((int) cpuPercentage);
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                System.getLogger(ServicesCPURun.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }
    
}

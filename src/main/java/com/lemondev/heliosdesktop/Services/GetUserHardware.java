package com.lemondev.heliosdesktop.Services;

import java.util.List;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.hardware.GraphicsCard;
import oshi.hardware.HWDiskStore;
import oshi.software.os.*;

abstract public class GetUserHardware {
    public static String getGPU() {
        List<GraphicsCard> cards = new SystemInfo().getHardware().getGraphicsCards();
        if(cards.isEmpty()) {
            return "No graphics cards found ):";
        }
        return cards.get(0).getName();
    }
    
    public static String getGPU2() {
        try {
            List<GraphicsCard> cards = new SystemInfo().getHardware().getGraphicsCards();
            if(cards.isEmpty()) {
                return "No graphics cards found ):";
            }
            return cards.get(1).getName();
        } catch (IndexOutOfBoundsException e) {
            return "";
        }
    }
     
    public static String getCPU() {
        SystemInfo si = new SystemInfo();
        CentralProcessor cpu = si.getHardware().getProcessor();
        
        String cpuName = cpu.getProcessorIdentifier().getName();
        return cpuName;
    }
    
    public static int getMemory() {
        SystemInfo si = new SystemInfo();
        GlobalMemory memory = si.getHardware().getMemory();
        
        final long totalBytes = memory.getTotal();
        final float totalMb = (float) (totalBytes / 1_000_000.0);
        
        return (int) totalMb;
    }
    
    public static String getOS() {
        SystemInfo si = new SystemInfo();
        OperatingSystem os = si.getOperatingSystem();
        
        String osFamily = os.getFamily();
        String osMaker = os.getManufacturer();
        
        return osFamily + " " + osMaker;
    }
    
    public static int getTotalStorage() {
        SystemInfo si = new SystemInfo();
        FileSystem fs = si.getOperatingSystem().getFileSystem();
        
        long totalStorageBytes = 0;
        for (HWDiskStore disk : si.getHardware().getDiskStores()) {
            totalStorageBytes += disk.getSize();
        }
        double totalStorageGiB = totalStorageBytes / Math.pow(1024, 3);
        
        return (int) totalStorageGiB;
    }
}

package module3;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// AndroidUsbManager.java
interface AndroidUsbManager {
    boolean isConnected(String deviceName);

    // Другие красивые методы
}

// WindowsUSBManager.java
class WindowsUSBManager {
    private final Set<String> connectedDevices = new HashSet<>(Arrays.asList("USB001", "Printer", "FlashDrive"));

    public boolean isDeviceConnected(String deviceName) {
        return connectedDevices.contains(deviceName);
    }

    // И ещё куча говнологики для API винды
}

// UsbAdapter.java
class UsbAdapter implements AndroidUsbManager {
    private final WindowsUSBManager windowsUSBManager;

    public UsbAdapter(WindowsUSBManager windowsUSBManager) {
        this.windowsUSBManager = windowsUSBManager;
    }

    @Override
    public boolean isConnected(String deviceName) {
        return windowsUSBManager.isDeviceConnected(deviceName);
    }

    // Другие красивые обёртки над вызовом windowsUSBManager

}

class _AppUsb {
    public static void main(String[] args) {
        AndroidUsbManager androidUsb = new UsbAdapter(new WindowsUSBManager());

        String device = "FlashDrive";

        System.out.println("Проверка подключения: " + androidUsb.isConnected(device));
    }
}
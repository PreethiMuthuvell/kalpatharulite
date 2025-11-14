package kalpatarulite;

import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.fazecast.jSerialComm.SerialPortEvent;
import javafx.application.Platform;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SerialPortReader {
    private SerialPort targetPort;
    private final int baudRate = 9600;
    private final GrossWeightListener listener;

    public interface GrossWeightListener {
        void onGrossWeightReceived(double grossWeight);
    }

    public SerialPortReader(GrossWeightListener listener) {
        this.listener = listener;
    }

    public void startReading() {
        if (targetPort != null && targetPort.isOpen()) {
            System.out.println("⚠️ COM3 is already open. Skipping reopen.");
            return;
        }

        targetPort = SerialPort.getCommPort("COM3"); // or detect dynamically
        targetPort.setBaudRate(baudRate);
        targetPort.setNumDataBits(8);
        targetPort.setParity(SerialPort.NO_PARITY);
        targetPort.setNumStopBits(SerialPort.ONE_STOP_BIT);

        if (targetPort.openPort()) {
            System.out.println("✔️ COM3 Opened Successfully!");
            targetPort.flushIOBuffers();
            printWindowsDeviceInfo("COM3");

            targetPort.addDataListener(new SerialPortDataListener() {
                @Override
                public int getListeningEvents() {
                    System.out.println("📡 Listener Registered: " + SerialPort.LISTENING_EVENT_DATA_AVAILABLE);
                    return SerialPort.LISTENING_EVENT_DATA_AVAILABLE;
                }

                @Override
                public void serialEvent(SerialPortEvent event) {
                    if (event.getEventType() != SerialPort.LISTENING_EVENT_DATA_AVAILABLE) return;
                   try {
                       int available = targetPort.bytesAvailable();
                       System.out.println("📥 Bytes available: " + available);
                       if (available <= 0) return;

                       byte[] newData = new byte[available];
                       int bytesRead = targetPort.readBytes(newData, newData.length);
                       System.out.println("📦 Bytes read: " + bytesRead);

                       if (bytesRead > 0) {
                           String received = new String(newData).trim();
                           System.out.println("📨 Received Data: " + received);

                           double grossWeight = parseWeightData(received);
                           System.out.println("👀 Gross weight: " + grossWeight);

                           Platform.runLater(() -> listener.onGrossWeightReceived(grossWeight));
                       }
                   }
                   catch (Exception e){
                       System.out.println("⚠️ Error reading serial data: " + e.getMessage());
                   }
                }
            });

        } else {
            System.out.println("❌ Failed to open COM3!");
        }
    }

    private void printWindowsDeviceInfo(String systemPortName) {
        try {
            Process process = Runtime.getRuntime().exec("wmic path Win32_SerialPort get DeviceID,Description,PNPDeviceID");
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains(systemPortName)) {
                    System.out.println("🖥️ Device Info: " + line.trim());
                    break;
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("❗ Unable to retrieve Windows device info: " + e.getMessage());
        }
    }

    private double parseWeightData(String weightData) {
        try {
            weightData = weightData.replaceAll("[^0-9.]", "");
            return Double.parseDouble(weightData);
        } catch (NumberFormatException e) {
            System.out.println("Invalid weight data: " + weightData);
            return 0.0;
        }
    }

    public void stopReading() {
        if (targetPort != null && targetPort.isOpen()) {
            targetPort.closePort();
            System.out.println("🔌 Port closed.");
        }
    }
}

interface WiFi {
    void sendData(String data);
}

interface Radio {
    void sendSignal(String signal); 
}

class Computer {
    String ipAddress;
    int cpuClock;
    int memory;
    int storage;

    Computer(String ipAddress, int cpuClock, int memory, int storage) {
        this.ipAddress = ipAddress;
        this.cpuClock = cpuClock;
        this.memory = memory;
        this.storage = storage;
    }

    void getInfo() {
        System.out.println("IP Address: " + ipAddress + ", CPU Clock: " + cpuClock + " MHz, Memory: " + memory + " GB, Storage: " + storage + " GB");
    }
}

class Desktop extends Computer implements WiFi {
    int battCapacity;

    Desktop(String ipAddress, int cpuClock, int memory, int storage, int battCapacity) {
        super(ipAddress, cpuClock, memory, storage);
        this.battCapacity = battCapacity;
    }

    @Override
    public void sendData(String data) {
        System.out.println("Sending data from Desktop via WiFi: " + data);
    }
}

class RaspberryPi extends Computer implements WiFi, Radio {
    int numSocket;

    RaspberryPi(String ipAddress, int cpuClock, int memory, int storage, int numSocket) {
        super(ipAddress, cpuClock, memory, storage);
        this.numSocket = numSocket;
    }

    @Override
    public void sendData(String data) {
        System.out.println("Sending data from RaspberryPi via WiFi: " + data);
    }

    @Override
    public void sendSignal(String signal) {
        System.out.println("Sending signal from RaspberryPi via Radio: " + signal);
    }
}

class Drone implements WiFi, Radio {
    int maxSpeed;
    int maxAltitude;

    Drone(int maxSpeed, int maxAltitude) {
        this.maxSpeed = maxSpeed;
        this.maxAltitude = maxAltitude;
    }

    @Override
    public void sendData(String data) {
        System.out.println("Sending data from Drone via WiFi: " + data);
    }

    @Override
    public void sendSignal(String signal) {
        System.out.println("Sending signal from Drone via Radio: " + signal);
    }
}

class Operator {
    void wifiControl(WiFi wifi, String data) {
        wifi.sendData(data);
    }

    void radioControl(Radio radio, String signal) {
        radio.sendSignal(signal);
    }
}

public class oop14 {
    public static void main(String[] args) {
        Desktop desktop = new Desktop("192.168.1.100", 3500, 16, 1000, 5000);
        RaspberryPi raspberryPi = new RaspberryPi("192.168.1.101", 1500, 4, 64, 4);
        Drone drone = new Drone(100, 500);
        Operator operator = new Operator();

        String wifiData = "Data from computer";
        String radioSignal = "Signal from computer";


        System.out.println("Controlling data desktop via wifi:");
        operator.wifiControl(desktop, wifiData);

        System.out.println("\nControlling data raspberrypi via wifi:");
        operator.wifiControl(raspberryPi, wifiData);

        System.out.println("\nControlling data drone via wifi:");
        operator.wifiControl(drone, wifiData);

        System.out.println("\nControlling data raspberrypi via radio:");
        operator.radioControl(raspberryPi, radioSignal);

        System.out.println("\nControlling data drone via radio:");
        operator.radioControl(drone, radioSignal);
    }
}
package Factory;

import Devices.*;

public class DeviceFactory {

    public static Device createDevice(String type) {
        switch (type.toLowerCase()) {
            case "light":
                return new Light();
            case "musicsystem":
                return new MusicSystem();
            case "thermostat":
                return new Thermostat();
            case "securitycamera":
                return new SecurityCamera();
            case "clock":
                return new Clock();
            case "tv":
                return new TV();
            default:
                System.out.println("Unknown device type");
                return null;
        }
    }
}

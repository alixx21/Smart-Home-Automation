package Factory;
import Decorators.*;
import Devices.Device;

public class DecoratorFactory {
    public static Device createDecorator(String type, Device device) {
        switch (type.toLowerCase()) {
            case "voice":
                return new Voicecontroldecorator(device);
            case "energy":
                return new Energysavingdecorator(device);
            case "remote":
                return new Remoteaccessdecorator(device);
            default:
                System.out.println("Unknown decorator type: ");
                return device;
        }
    }
}

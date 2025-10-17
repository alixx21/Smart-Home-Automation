package Decorators;
import Devices.Device;

public class Remoteaccessdecorator extends Devicedecorator{
    public Remoteaccessdecorator(Device dev) {
        super(dev);
    }

    @Override
    public void turnon(){
        System.out.println("Connected by internet");
        dev.turnon();
    };

    @Override
    public void turnoff(){
        System.out.println("Disconnected by internet");
        dev.turnoff();
    }
}

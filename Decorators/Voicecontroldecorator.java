package Decorators;
import Devices.Device;

public class Voicecontroldecorator extends Devicedecorator{
    public Voicecontroldecorator(Device dev) {
        super(dev);
    }

    @Override
    public void turnon(){
        System.out.println("Voice control activated");
        dev.turnon();
    }

    @Override
    public void turnoff(){
        System.out.println("Voice control deactivated");
        dev.turnoff();
    }
}

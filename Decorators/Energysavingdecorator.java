package Decorators;
import Devices.Device;
import Devices.Light;
import Devices.MusicSystem;

public class Energysavingdecorator extends Devicedecorator{
    public Energysavingdecorator(Device dev) {
        super(dev);
    }

    @Override
    public void turnon(){
        System.out.println("Energysaving activated, efficiency:30%");
        dev.turnoff();
    };


    @Override
    public void turnoff(){
        System.out.println("Energysaving deactivated, efficiency:100%");
        dev.turnon();
    }

}

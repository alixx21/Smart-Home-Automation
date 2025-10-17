package Decorators;
import Devices.*;

public abstract class Devicedecorator implements Device {
    protected Device dev ;
    protected Devicedecorator(Device dev){
        this.dev = dev;
    }
}

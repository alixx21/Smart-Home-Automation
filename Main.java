import java.util.Scanner;
import java.util.Scanner;
import Devices.*;
import Decorators.*;
import Facade.*;
import Factory.DeviceFactory;
import Bridge.*;

public class Main {
    public static void main(String[] args) {

        Light light = new Light();
        MusicSystem musicSystem = new MusicSystem();
        Thermostat thermostat = new Thermostat();
        SecurityCamera camera = new SecurityCamera();
        Clock clock = new Clock();
        TV tv = new TV();

        SmartController lightCtrl = new SmartController(light);
        SmartController musicCtrl = new SmartController(musicSystem);
        SmartController thermostatCtrl = new SmartController(thermostat);
        SmartController cameraCtrl = new SmartController(camera);
        SmartController clockCtrl = new SmartController(clock);
        SmartController tvCtrl = new SmartController(tv);

        Autosystem autosystem = new Autosystem(light, musicSystem, thermostat, camera, clock, tv);

        Menu menu = new Menu(light, thermostat, musicSystem, camera, clock, tv,lightCtrl, thermostatCtrl, musicCtrl, cameraCtrl, clockCtrl, tvCtrl,
                autosystem);

        menu.start();
    }
}


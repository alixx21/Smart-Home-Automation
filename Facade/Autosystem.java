package Facade;
import Devices.*;
import Decorators.*;

import java.util.Scanner;


public class Autosystem {
    private Device light;
    private Device musicSystem;
    private Device thermostat;
    private Device clock;
    private Device securityCamera;
    private Device tv;

    public Autosystem(Device light, Device musicSystem, Device thermostat, Device clock, Clock securityCamera, TV tv) {
        this.light = light;
        this.musicSystem = musicSystem;
        this.thermostat = thermostat;
        this.clock = clock;
        this.securityCamera = securityCamera;
        this.tv = tv;
    }

    public void activateVoiceControl() {
        Scanner scanner = new Scanner(System.in);
        light = new Voicecontroldecorator(light);
        musicSystem = new Voicecontroldecorator(musicSystem);
        System.out.println("Voice Control activated for devices:\n1. Light\n2. Music");
        System.out.println("Choose device:");
        int choice = scanner.nextInt();
        if (choice == 1) {
            light.turnon();
        }else musicSystem.turnon();
    }

    public void activateEnergySaving() {
        System.out.println("Energy Saving mode enabled:");
        thermostat = new Energysavingdecorator(thermostat);
        light = new Energysavingdecorator(light);
        thermostat.turnon();
        ((Light)light).sideLight();
    }

    public void enableRemoteAccess() {
        System.out.println("Remote Access enabled:");
        light = new Remoteaccessdecorator(light);
        light.turnon();
    }

    public void activateNightMode() {
        System.out.println("Night Mode activated:");
        light.turnoff();
        musicSystem.turnoff();
        thermostat.turnon();
        tv.turnoff();
        System.out.println("Temperature set to 18°C");
        ((Clock)clock).setAlarm(8);
    }

    public void activatePartyMode() {
        System.out.println("Party Mode activated:");
        ((Light)light).sideLight();
        ((Light)light).blinkTest();
        musicSystem.turnon();
        ((MusicSystem)musicSystem).volumeUp(30);
    }

    public void leaveHomeMode() {
        System.out.println("Away Mode activated:");
        light.turnoff();
        musicSystem.turnoff();
        thermostat.turnoff();
        securityCamera.turnon();
        ((SecurityCamera)securityCamera).startRecording();
        ((SecurityCamera)securityCamera).detectMotion();
        System.out.println("All systems secured.");
    }

    public void atHomeMode() {
        System.out.println("Home Mode activated:");
        light.turnon();
        musicSystem.turnon();
        ((MusicSystem)musicSystem).volumeDown(30);
        ((SecurityCamera)securityCamera).stopRecording();
        thermostat.turnon();
        System.out.println("All systems active now.Welcome back.");
    }
    public void studytimeMode(){
        System.out.println("Study time activated");
        ((Light)light).sideLight();
        ((MusicSystem)musicSystem).volumeDown(40);
        securityCamera.turnon();
    }
}


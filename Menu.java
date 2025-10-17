import java.util.Scanner;

import Devices.*;
import Bridge.*;
import Facade.*;

public class Menu {
    private Scanner sc = new Scanner(System.in);
    private Light light;
    private Thermostat thermostat;
    private MusicSystem musicSystem;
    private SecurityCamera camera;
    private Clock clock;
    private TV tv;
    private SmartController lightCtrl;
    private SmartController thermostatCtrl;
    private SmartController musicCtrl;
    private SmartController cameraCtrl;
    private SmartController clockCtrl;
    private SmartController tvCtrl;

    private Autosystem autosystem;

    public Menu(Light light, Thermostat thermostat, MusicSystem musicSystem, SecurityCamera camera, Clock clock, TV tv, SmartController lightCtrl, SmartController thermostatCtrl,
                SmartController musicCtrl, SmartController cameraCtrl, SmartController clockCtrl, SmartController tvCtrl, Autosystem autosystem) {
        this.light = light;
        this.thermostat = thermostat;
        this.musicSystem = musicSystem;
        this.camera = camera;
        this.clock = clock;
        this.tv = tv;
        this.lightCtrl = lightCtrl;
        this.thermostatCtrl = thermostatCtrl;
        this.musicCtrl = musicCtrl;
        this.cameraCtrl = cameraCtrl;
        this.clockCtrl = clockCtrl;
        this.tvCtrl = tvCtrl;

        this.autosystem = autosystem;
    }

    public void start() {
        while (true) {
            System.out.println("\nSMART HOME SYSTEM");
            System.out.println("1. Manage Devices");
            System.out.println("2. Smart Functions");
            System.out.println("3. Modes");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    manageDevicesMenu();
                    break;
                case 2:
                    smartFunctionsMenu();
                    break;
                case 3:
                    modesMenu();
                    break;
                case 4:
                    System.out.println("Exiting Smart Home System...");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void manageDevicesMenu() {
        while (true) {
            System.out.println("\nMANAGE DEVICES");
            System.out.println("1. Light");
            System.out.println("2. Thermostat");
            System.out.println("3. Music System");
            System.out.println("4. Security Camera");
            System.out.println("5. Clock");
            System.out.println("6. TV");
            System.out.println("7. Back");
            System.out.print("Choose a device: ");

            int deviceChoice = sc.nextInt();
            switch (deviceChoice) {
                case 1:
                    light.showDeviceMenulight(sc, lightCtrl);
                    break;
                case 2:
                    thermostat.showDeviceMenuthermo(sc, thermostatCtrl);
                    break;
                case 3:
                    musicSystem.showDeviceMenumusic(sc, musicCtrl);
                    break;
                case 4:
                    camera.showDeviceMenucamera(sc, cameraCtrl);
                    break;
                case 5:
                    clock.showDeviceMenuclock(sc, clockCtrl);
                    break;
                case 6:
                    tv.showDeviceMenutv(sc, tvCtrl);
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid device selection.");
            }
        }
    }



private void smartFunctionsMenu() {
        while (true) {
            System.out.println("\nSMART FUNCTIONS");
            System.out.println("1. Voice Control");
            System.out.println("2. Energy Saving");
            System.out.println("3. Remote Access");
            System.out.println("4. Back");
            System.out.print("Choose a function: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    autosystem.activateVoiceControl();
                    break;
                case 2:
                    autosystem.activateEnergySaving();
                    break;
                case 3:
                    autosystem.enableRemoteAccess();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void modesMenu() {
        while (true) {
            System.out.println("\nMODES");
            System.out.println("1. Night Mode");
            System.out.println("2. Party Mode");
            System.out.println("3. Away Mode");
            System.out.println("4. Home Mode");
            System.out.println("5. Study Time Mode");
            System.out.println("6. Back");
            System.out.print("Choose a mode: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    autosystem.activateNightMode();
                    break;
                case 2:
                    autosystem.activatePartyMode();
                    break;
                case 3:
                    autosystem.leaveHomeMode();
                    break;
                case 4:
                    autosystem.atHomeMode();
                    break;
                case 5:
                    autosystem.studytimeMode();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid mode. Try again.");
            }
        }
    }
}

package Devices;

import Bridge.DeviceController;
import java.util.Scanner;

public class MusicSystem implements Device {
    private boolean isOn = false;
    private int volume = 50; // громкость от 0 до 100
    private String[] playlist = {
            "Dobro Vecer",
            "Hypnodancer",
            "I Was Made For Loving You",
            "New Jeans Jersey Club",
            "ILoveUIHateU",
            "Moonlight",
            "Airplane Mode",
            "Phantom",
            "#Miles",
            "I Got Love",
            "Tell Me"
    };
    private int musicId = -1;

    @Override
    public void turnon() {
        isOn = true;
        System.out.println("Turning on music system...");
        System.out.println("Please choose a music (1-" + playlist.length + "):");
        for (int i = 0; i < playlist.length; i++) {
            System.out.println((i + 1) + ": " + playlist[i]);
        }

        Scanner sc = new Scanner(System.in);
        musicId = sc.nextInt() - 1;

        if (musicId >= 0 && musicId < playlist.length) {
            System.out.println("Playing music: " + playlist[musicId]);
            musicId++;
        } else {
            System.out.println("Invalid music number.");
            musicId = 0;
        }
    }

    @Override
    public void turnoff() {
        isOn = false;
        System.out.println("Music System turned OFF");
    }

    public void playCurrent() {
        if (musicId < 0 || musicId >= playlist.length) {
            System.out.println("No music selected. Please choose a track first.");
            return;
        }
        System.out.println("Playing: " + playlist[musicId]);
    }

    public void nextMusic() {
        if (musicId >= playlist.length - 1) {
            musicId = 0;
        } else {
            musicId++;
        }
        System.out.println("Next music → " + playlist[musicId]);
    }

    public void prevMusic() {
        System.out.println("Sorry, you can't listen previous music. Try premium version to have access.");
    }

    public void volumeUp(int percent) {
        volume += percent;
        if (volume > 100) volume = 100;
        System.out.println("Volume increased to " + volume + "%");
    }

    public void volumeDown(int percent) {
        volume -= percent;
        if (volume < 0) volume = 0;
        System.out.println("Volume decreased to " + volume + "%");
    }

    public void pause() {
        System.out.println("Music paused.");
    }

    public void showPlaylist() {
        System.out.println("\nYOUR PLAYLIST");
        for (int i = 0; i < playlist.length; i++) {
            System.out.println((i + 1) + ". " + playlist[i]);
        }
    }

    public void showDeviceMenumusic(Scanner sc, DeviceController controller) {
        while (true) {
            System.out.println("\nMUSIC SYSTEM MENU");
            System.out.println("1. Turn On");
            System.out.println("2. Turn Off");
            System.out.println("3. Playlist");
            System.out.println("4. Back");
            System.out.print("Choose an action: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    controller.controlon();
                    musicOperations(sc);
                    break;
                case 2:
                    controller.controloff();
                    break;
                case 3:
                    showPlaylist();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void musicOperations(Scanner sc) {
        while (true) {
            System.out.println("\nMUSIC OPERATIONS");
            System.out.println("1. Play Current Song");
            System.out.println("2. Next Song");
            System.out.println("3. Prev Song");
            System.out.println("4. Pause");
            System.out.println("5. Volume Up");
            System.out.println("6. Volume Down");
            System.out.println("7. Show Playlist");
            System.out.println("8. Back");
            System.out.print("Choose operation: ");
            int op = sc.nextInt();

            switch (op) {
                case 1:
                    playCurrent();
                    break;
                case 2:
                    nextMusic();
                    break;
                case 3:
                    prevMusic();
                    break;
                case 4:
                    pause();
                    break;
                case 5:
                    System.out.print("Increase by (%): ");
                    int up = sc.nextInt();
                    volumeUp(up);
                    break;
                case 6:
                    System.out.print("Decrease by (%): ");
                    int down = sc.nextInt();
                    volumeDown(down);
                    break;
                case 7:
                    showPlaylist();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

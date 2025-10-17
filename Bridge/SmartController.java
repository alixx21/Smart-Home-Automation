package Bridge;
import Devices.Device;

public class SmartController extends DeviceController {
    public SmartController(Device device) {
        super(device);
    }

    @Override
    public void controlon(){
        System.out.println("Smart controller control turn on:" + device.getClass().getSimpleName());
        device.turnon();
    }

    @Override
    public void controloff(){
        System.out.println("Smart controller control turn off:" + device.getClass().getSimpleName());
        device.turnoff();
    }

}


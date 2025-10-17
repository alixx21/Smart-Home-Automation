package Bridge;

import Devices.Device;

public abstract class DeviceController {
    protected Device device;
    public DeviceController(Device device) {
        this.device = device;
    }

    public abstract void controlon();
    public abstract void controloff();
}

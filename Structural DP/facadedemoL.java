// Interface
interface ControlSystem {
    void control();
}

// Subsystem 1: Light
class LightSystem implements ControlSystem {
    @Override
    public void control() {
        System.out.println("Light is ON");
    }
}

// Subsystem 2: Temperature
class TemperatureSystem implements ControlSystem {
    @Override
    public void control() {
        System.out.println("Temperature is set to 40°C");
    }
}

// Facade Class
class HomeFacade {
    private ControlSystem lightSystem;
    private ControlSystem temperatureSystem;

    public HomeFacade() {
        this.lightSystem = new LightSystem();
        this.temperatureSystem = new TemperatureSystem();
    }

    public void controlHome() {
        System.out.println("Smart Home System Starting...");
        lightSystem.control();
        temperatureSystem.control();
        System.out.println("Smart Home System Finished");
    }
}

// Main Class
public class facadedemoL {
    public static void main(String[] args) {
        HomeFacade home = new HomeFacade();
        home.controlHome();
    }
}

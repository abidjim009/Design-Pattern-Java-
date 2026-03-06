// Step 1: State Interface
interface ACState {
    void pressButton(ACControl ac);
}

// Step 2: Concrete States

class ACOffState implements ACState {
    public void pressButton(ACControl ac) {
        System.out.println("AC is OFF now");
        ac.setState(new ACOnState());
    }
}

class ACOnState implements ACState {
    public void pressButton(ACControl ac) {
        System.out.println("AC is ON now");
        ac.setState(new ACOnCoolingState());
    }
}

class ACOnCoolingState implements ACState {
    public void pressButton(ACControl ac) {
        System.out.println("AC is in COOLING mode");
        ac.setState(new ACOffState());
    }
}

// Step 3: Context Class

class ACControl {
    private ACState state;

    public ACControl() {
        state = new ACOffState(); // initial state
    }

    public void setState(ACState state) {
        this.state = state;
    }

    public void pressButton() {
        state.pressButton(this);
    }
}

// Step 4: Main Class

public class StatePatternDemo1 {
    public static void main(String[] args) {

        ACControl ac = new ACControl();

        ac.pressButton();
        ac.pressButton();
        ac.pressButton();
    }
}

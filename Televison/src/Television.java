public class Television {
    private boolean powerState;


    public void turnOn() {
        powerState = true;
    }

    public void turnOff() {

        powerState = false;
    }

    public boolean getState() {
        return powerState;
    }

}
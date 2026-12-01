public class AirConditioner {

    private boolean isOn;
    private int temperature = 16;

    public boolean getOnButton() {
        return isOn;
    }

    public void turnOn() {
        isOn = true;
    }

    public void turnoff() {
        isOn = false;
    }

    public int getTemperature() {
        return temperature;
    }

    public void increaseTemperature() {
        if (temperature <= 30) {
            temperature = temperature + 1;
        }
    }

    public void decreaseTemperature() {
        if (temperature > 16) {
            temperature = temperature - 1;
        }
    }
}

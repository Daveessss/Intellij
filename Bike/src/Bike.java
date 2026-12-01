public class Bike {
    private boolean isOn;
    private  int acceleartion;
    private int gear = 1;

    public boolean getBike() {
        return isOn;
    }

    public void turnBikeOn() {
        isOn = true;
    }
    public void turnBikeOff() {
        isOn = false;
    }

    public int getAcceleartion(){
        return acceleartion;
    }

    public int getGear(){
        return gear;
    }
}
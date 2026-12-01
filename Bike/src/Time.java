public class Time {
    private int hour;
    private int minutes;
    private int seconds;

    public Time(int hour, int minutes, int seconds){
        timeValidtor(hour, minutes, seconds);
        this.hour = hour;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    public void timeValidtor(int hour, int minutes, int seconds){
        hourValidator(hour);
        minutesValidator(minutes);
        secondsValidator(seconds);
    }

    public void hourValidator(int hour){
        boolean isInvalidHour = hour < 0 || hour >= 24;
        if(isInvalidHour) throw new IllegalArgumentException("Invalid-Hour");
    }

    public void minutesValidator(int minutes){
        boolean isInvalidMinutes = minutes < 0 || minutes >= 60;
        if(isInvalidMinutes) throw new IllegalArgumentException("Invalid-Minutes");
    }

    public void secondsValidator(int seconds){
        boolean isInvalidSeconds = seconds < 0 || seconds >= 60;
        if(isInvalidSeconds) throw new IllegalArgumentException("Invalid-Second");
    }

    public void setTime(int hour, int minutes, int seconds){
        timeValidtor(hour, minutes, seconds);
        this.hour = hour;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    public Time(int hour, int minutes, int seconds) {
        if (hour < 0 || hour >= 24 || minutes < 0 || minutes >= 60 || seconds < 0 || seconds >= 60) {
            throw new IllegalArgumentException("Invalid-time")
        }
        this.hour = hour;
        this.minutes = minutes;
        this.seconds = seconds;
    }
}

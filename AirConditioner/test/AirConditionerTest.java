import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AirConditionerTest {


    @Test
    public void testThatTheAirConditionerIsOn() {
        AirConditioner conditioner = new AirConditioner();
        conditioner.turnOn();
        Assertions.assertTrue(conditioner.getOnButton());
    }


    @Test
    public void testThatTheAirConditionerIsOff() {
        AirConditioner conditioner = new AirConditioner();
        conditioner.turnoff();
        Assertions.assertFalse(conditioner.getOnButton());
    }

    @Test
    public void testThatTheTemperatureCanBeIncreased() {
        AirConditioner conditioner = new AirConditioner();
        conditioner.increaseTemperature();
        Assertions.assertEquals(17, conditioner.getTemperature());
    }

    @Test
    public void testThatTheTemperatureCanBeDecreased() {
        AirConditioner conditioner = new AirConditioner();
        conditioner.increaseTemperature();
        conditioner.increaseTemperature();
        conditioner.increaseTemperature();

        conditioner.decreaseTemperature();
        conditioner.decreaseTemperature();
        Assertions.assertEquals(17, conditioner.getTemperature());
    }

 
    

}
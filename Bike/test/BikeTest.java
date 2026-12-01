import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BikeTest {

    @Test
    public void testThatBikeCanBeTurnedOn() {
        Bike bike = new Bike();
        bike.turnBikeOn();
        Assertions.assertTrue(bike.getBike());
    }

    @Test
    public void testThatBikeCanBeTurnedOff(){
        Bike bike = new Bike();
        bike.turnBikeOff();
        Assertions.assertFalse(bike.getBike());
    }

    @Test
    public void  testThatBikeCanBeAccelerated(){
        Bike bike = new Bike();
        bike.turnBikeOn();
    }
}

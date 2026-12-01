import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


 public class TelevisionTest {

     @Test
     public void testThatTheTelevisionIsOffByDefaultAndCanBeTurnedOn() {
         Television television = new Television();

         assertEquals(false, television.getState());

         television.turnOn();
         assertEquals(true, television.getState());
     }
     @Test
     public void testThatTheTelevisionIsOnByDefaultAndCanBeTurnedOff() {
         Television television = new Television();

         television.turnOn();
         assertEquals(false, television.getState());

         television.turnOff();
         assertEquals(true, television.getState());
     }

     @Test
     public  void testThatICanIncreaseTheVolumeButton(){

     }


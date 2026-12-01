import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SwitchTest {

    private Button button;

    @BeforeEach
    public void setup(){
        button = new Button("OFF");
    }

    @Test
    public void testThatSwitchIsOff(){
        assertEquals("off",button.getState());
    }

    @Test
    public void testThatSwitchIsOn(){
        assertEquals("OFF",button.getState());


    }
}

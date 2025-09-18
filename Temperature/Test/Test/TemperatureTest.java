import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TemperatureTest {
    @Test
    public void TestThatACDOesNotWorkWhenTurnedOff(){
        Temperature temperature = new Temperature();
        temperature.setIsPower(false);

        assertEquals("Aircondition is turned off",temperature.getTemperature());
    }
    @Test
    public void TestThatACisWorkingWhenTurnedOn(){
        Temperature temperature = new Temperature();
        temperature.setIsPower(true);
        temperature.setTemperature(25);
        temperature.temperatureIncrease();

        assertEquals("26",temperature.getTemperature());
    }
    @Test
    public void TestThatTemperatureIsIncreasing() {
        Temperature temperature = new Temperature();
        temperature.setIsPower(true);
        temperature.setTemperature(22);
        temperature.temperatureIncrease();

        assertEquals("23", temperature.getTemperature());
    }
    @Test
    public void TestThatTemperatureIsDecreasing() {
        Temperature temperature = new Temperature();
        temperature.setIsPower(true);
        temperature.setTemperature(22);
        temperature.temperatureDecrease();

        assertEquals("21", temperature.getTemperature());
    }
    @Test
    public void TestThatTemperatureDoesNotIncreaseWhenItReachesItsLimit(){
        Temperature temperature = new Temperature();
        temperature.setIsPower(true);
        temperature.setTemperature(30);
        temperature.temperatureIncrease();

        assertEquals("30", temperature.getTemperature());
    }
    @Test
    public void TestThatTemperatureDoesNotDecreaseWhenItReachesItLimit(){
        Temperature temperature = new Temperature();
        temperature.setIsPower(true);
        temperature.setTemperature(16);
        temperature.temperatureDecrease();

        assertEquals("16", temperature.getTemperature());
    }
    @Test
    public void TestThatACNameDisplays(){
        Temperature temperature = new Temperature();
        temperature.setModelName("Silver");

        assertEquals("Silver", temperature.getModelName());
    }
        }
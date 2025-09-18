public class Temperature {
    private int temperature = 22;
    private boolean isPower = false;
    private String modelName;

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }
    public String getModelName() {
        return modelName;
    }
    public void setTemperature(int temperature) {
        if(isPower && temperature >= 16 && temperature <= 30) {
            this.temperature = temperature;
        }
    }
    public String getTemperature() {
        if (isPower == false){
            return "Aircondition is turned off";
        }
        return String.valueOf(temperature);
    }
    public void temperatureDecrease() {
        if (isPower && temperature > 16 && temperature < 30) {
            temperature--;
        }
    }
     public void temperatureIncrease() {
        if (isPower && temperature > 16 && temperature < 30) {
            temperature++;
        }
     }
     public boolean getIsPower() {
        return isPower;
     }
     public void setIsPower(boolean isPower) {
        this.isPower = isPower;
     }
     public void turnOff() {
        isPower = false;
     }
     public void turnOn(){
        isPower = true;
     }
        }
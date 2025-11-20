package vehiclemanagementsystem;

public class HeaterStrategy implements ClimateControl {

 @Override
 public void adjustTemperature(int temperature) {
     System.out.println("Heater temperature set to: " + temperature + "°C");
 }

 @Override
 public void turnOffClimate() {
     System.out.println("Heater turned off.");
 }
}

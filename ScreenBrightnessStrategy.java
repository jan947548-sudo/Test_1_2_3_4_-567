package vehiclemanagementsystem;

//ScreenBrightnessStrategy.java
public class ScreenBrightnessStrategy implements LightingControl {

 @Override
 public void adjustLighting(int level) {
     System.out.println("Adjusting screen brightness to level: " + level);
 }

 @Override
 public void turnOffLighting() {
     System.out.println("Screen brightness turned off.");
 }
}

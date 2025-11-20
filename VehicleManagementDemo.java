package vehiclemanagementsystem;

//VehicleManagementDemo.java
public class VehicleManagementDemo {
 public static void main(String[] args) {

     VehicleManagementSystem vms = new VehicleManagementSystem();

     vms.setMediaControl(new AudioPlayerStrategy());
     vms.setLightingControl(new ScreenBrightnessStrategy());
     vms.setClimateControl(new HeaterStrategy());

     vms.startMedia();
     vms.adjustLighting(70);
     vms.adjustTemperature(25);

     vms.stopMedia();
     vms.turnOffLighting();
     vms.turnOffClimate();
 }
}

package vehiclemanagementsystem;

//VehicleManagementSystem.java
public class VehicleManagementSystem {
 private MediaControl mediaControl;
 private LightingControl lightingControl;
 private ClimateControl climateControl;

 // Dependency Injection through setters
 public void setMediaControl(MediaControl mediaControl) {
     this.mediaControl = mediaControl;
 }

 public void setLightingControl(LightingControl lightingControl) {
     this.lightingControl = lightingControl;
 }

 public void setClimateControl(ClimateControl climateControl) {
     this.climateControl = climateControl;
 }

 // Operations
 public void startMedia() {
     if (mediaControl != null) mediaControl.play();
 }

 public void stopMedia() {
     if (mediaControl != null) mediaControl.stop();
 }

 public void adjustLighting(int level) {
     if (lightingControl != null) lightingControl.adjustLighting(level);
 }

 public void turnOffLighting() {
     if (lightingControl != null) lightingControl.turnOffLighting();
 }

 public void adjustTemperature(int temperature) {
     if (climateControl != null) climateControl.adjustTemperature(temperature);
 }

 public void turnOffClimate() {
     if (climateControl != null) climateControl.turnOffClimate();
 }
}

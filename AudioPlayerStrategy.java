package vehiclemanagementsystem;

public class AudioPlayerStrategy implements MediaControl {

 @Override
 public void play() {
     System.out.println("Audio player started.");
 }

 @Override
 public void stop() {
     System.out.println("Audio player stopped.");
 }
}


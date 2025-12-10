 public class MusicPlayer implements Playable {
    
    @Override
    public void play() {
        System.out.println("Playing audio file...");
    }
    
    @Override
    public void stop() {
        System.out.println("Audio playback stopped.");
    }
    
    // متد اضافی مخصوص موزیک
    public void setVolume(int level) {
        System.out.println("Setting volume to: " + level);
    }
}
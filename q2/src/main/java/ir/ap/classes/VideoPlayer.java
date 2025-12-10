 public class VideoPlayer implements Playable {
    
    @Override
    public void play() {
        System.out.println("Rendering video pixels...");
    }
    
    @Override
    public void stop() {
        System.out.println("Video playback stopped.");
    }
    
    // متد اضافی مخصوص ویدیو
    public void setResolution(int width, int height) {
        System.out.println("Setting resolution to: " + width + "x" + height);
    }
}
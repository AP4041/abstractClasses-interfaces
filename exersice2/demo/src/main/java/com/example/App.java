import java.util.ArrayList;

interface Playable {
    void play();
    void stop();
}

class MusicPlayer implements Playable {
    
    @Override
    public void play() {
        System.out.println("Playing audio file...");
    }
    
    @Override
    public void stop() {
        System.out.println("Music stopped.");
    }
}

class VideoPlayer implements Playable {
    
    @Override
    public void play() {
        System.out.println("Rendering video pixels...");
    }
    
    @Override
    public void stop() {
        System.out.println("Video stopped.");
    }
}

public class MediaPlayerSystem {
    public static void main(String[] args) {
        ArrayList<Playable> players = new ArrayList<>();
        
        players.add(new MusicPlayer());
        players.add(new VideoPlayer());
        
        System.out.println("Playing all media files:");
        for (Playable player : players) {
            player.play();
        }
        
        System.out.println("\nStopping all media files:");
        for (Playable player : players) {
            player.stop();
        }
        
        System.out.println("\nTotal players: " + players.size());
    }
}
package main.java.com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        
        ArrayList<Playable> playables = new ArrayList<>();

        playables.add( new MusicPlayer() , new VideoPlayer());

        for(Playable p : playables){
            p.play();
        }
    } 
    
}

package BoundedTypes;

import java.util.*;

public class PlaylistApp {
    public static void main(String[] args) {// ArrayList: Main Library (optimized for fast index lookups)
        List<String> musicLibrary = new ArrayList<>(); /// optimized for fast accessing in dynamcally
        musicLibrary.add("Song A");
        musicLibrary.add("Song B");
        musicLibrary.add("Song C");
        
        System.out.println("Quick lookup from Library index 1: " + musicLibrary.get(1));

        // LinkedList: Active Play Queue (optimized for dynamic insertions/deletions)
        LinkedList<String> playQueue = new LinkedList<>();
        playQueue.add("Song A");
        playQueue.add("Song C");
        
        // User inserts "Song B" right next (index 1) dynamically
        playQueue.add(1, "Song B");
        System.out.println("Dynamic Play Queue: " + playQueue);
        
        // Removing played songs from the front efficiently
        playQueue.removeFirst();
        System.out.println("Play Queue after playing first track: " + playQueue);
    }
}

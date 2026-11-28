
import java.util.*;

public class GamingPlatformApp {
    public static void main(String[] args) {
        // HashSet: Unique active session players (Fast, unordered)
        Set<String> activePlayers = new HashSet<>();
        activePlayers.add("ShadowKnight");
        activePlayers.add("CyberNinja");
        activePlayers.add("ShadowKnight"); // Duplicate login ignored
        
        System.out.println("Active Online Players (HashSet): " + activePlayers);

        // TreeSet: Sorted High Score Board (Automatically sorted in natural order)
        Set<String> leaderboard = new TreeSet<>();
        leaderboard.add("ZZZZZ: 9500 pts");
        leaderboard.add("AAAAA: 12000 pts");
        leaderboard.add("BBBBB: 8100 pts");
        
        System.out.println("Sorted Leaderboard (TreeSet): " + leaderboard);
    }
}
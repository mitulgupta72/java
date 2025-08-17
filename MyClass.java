import java.util.*;

class Player {
    private int playerId;
    private String playerName;
    private int runs;
    private String playerType;
    private String matchType;

    // Parameterized constructor
    public Player(int playerId, String playerName, int runs, String playerType, String matchType) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.runs = runs;
        this.playerType = playerType;
        this.matchType = matchType;
    }

    // Getters
    public int getPlayerId() {
        return playerId;
    }

    public String getPlayerType() {
        return playerType;
    }

    public String getMatchType() {
        return matchType;
    }

    public int getRuns() {
        return runs;
    }
}

public class MyClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Read input for 4 Player objects
        Player[] players = new Player[4];
        for (int i = 0; i < 4; i++) {
            int playerId = scanner.nextInt();
            scanner.nextLine();  // Clear the newline character
            String playerName = scanner.nextLine();
            int runs = scanner.nextInt();
            scanner.nextLine();  // Clear the newline character
            String playerType = scanner.nextLine();
            String matchType = scanner.nextLine();
            players[i] = new Player(playerId, playerName, runs, playerType, matchType);
        }

        // Read the additional input for playerType and matchType
        String playerTypeInput = scanner.nextLine();
        String matchTypeInput = scanner.nextLine();

        // Call findPlayerWithLowestRuns and display the result
        int lowestRuns = findPlayerWithLowestRuns(players, playerTypeInput);
        if (lowestRuns > 0) {
            System.out.println(lowestRuns);
        } else {
            System.out.println("No such player");
        }

        // Call findPlayerByMatchType and display the result
        Player[] matchedPlayers = findPlayerByMatchType(players, matchTypeInput);
        if (matchedPlayers != null) {
            for (Player player : matchedPlayers) {
                System.out.println(player.getPlayerId());
            }
        } else {
            System.out.println("No Player with given matchType");
        }
        
        scanner.close();
    }

    // Method to find the player with the lowest runs of a given playerType
    public static int findPlayerWithLowestRuns(Player[] players, String playerType) {
        int minRuns = Integer.MAX_VALUE;
        boolean found = false;
        
        for (Player player : players) {
            if (player.getPlayerType().equalsIgnoreCase(playerType)) {
                found = true;
                if (player.getRuns() < minRuns) {
                    minRuns = player.getRuns();
                }
            }
        }
        
        return found ? minRuns : 0;
    }

    // Method to find players by matchType in descending order of playerId
    public static Player[] findPlayerByMatchType(Player[] players, String matchType) {
        List<Player> matchedPlayers = new ArrayList<>();
        
        for (Player player : players) {
            if (player.getMatchType().equalsIgnoreCase(matchType)) {
                matchedPlayers.add(player);
            }
        }
        
        if (matchedPlayers.isEmpty()) {
            return null;
        }
        
        matchedPlayers.sort((p1, p2) -> Integer.compare(p2.getPlayerId(), p1.getPlayerId()));
        return matchedPlayers.toArray(new Player[0]);
    }
}

package bites.examples;

import java.util.HashMap;

public class RockPaperScissors {

    static HashMap<String, HashMap<String, String>> rules = new HashMap<String, HashMap<String, String>>();

    public static void main(String[] args) {
        rules.put("rock", new HashMap<>());
        rules.get("rock").put("rock", "it's a draw");
        rules.get("rock").put("paper", "player Two wins");
        rules.get("rock").put("scissors", "player One wins");

        rules.put("paper", new HashMap<>());
        rules.get("paper").put("paper", "it's a draw");
        rules.get("paper").put("scissors", "player Two wins");
        rules.get("paper").put("rock", "player One wins");

        rules.put("paper", new HashMap<>());
        rules.get("paper").put("paper", "it's a draw");
        rules.get("paper").put("scissors", "player Two wins");
        rules.get("paper").put("rock", "player One wins");

        System.out.println(RockPaperScissors.play("rock", "scissors"));
    }

    public static String play(String playerOne, String playerTwo) {
        return rules.get(playerOne).get(playerTwo);
    }
}

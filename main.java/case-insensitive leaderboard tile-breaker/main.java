import java.util.Arrays;
import java.util.Comparator;

public class Leaderboard {

    static String[] rankPlayers(
        String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException(
                "Array lengths must be equal");
        }

        Integer[] index = new Integer[players.length];

        for (int i = 0; i < index.length; i++) {
            index[i] = i;
        }

        Arrays.sort(index, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {

                int result = Integer.compare(
                    scores[b], scores[a]);

                if (result != 0) {
                    return result;
                }

                return String.CASE_INSENSITIVE_ORDER.compare(
                    players[a], players[b]);
            }
        });

        String[] ranked = new String[players.length];

        for (int i = 0; i < index.length; i++) {
            ranked[i] = players[index[i]];
        }

        return ranked;
    }

    public static void main(String[] args) {

        String[] players = {"Ravi", "arun", "Priya", "Bala"};
        int[] scores = {90, 95, 90, 95};

        System.out.println(Arrays.toString(
            rankPlayers(players, scores)));
    }
}
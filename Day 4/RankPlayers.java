import java.util.Arrays;
import java.util.Comparator;

class RankPlayers {

    static void rankPlayers(String[] players, int[] scores) {

        Integer index[] = new Integer[players.length];

        for (int i = 0; i < players.length; i++) {
            index[i] = i;
        }

        Arrays.sort(index, new Comparator<Integer>() {

            public int compare(Integer a, Integer b) {

                if (scores[a] != scores[b]) {
                    return Integer.compare(scores[b], scores[a]);
                }

                return players[a].compareToIgnoreCase(players[b]);
            }
        });

        String sortedPlayers[] = new String[players.length];

        for (int i = 0; i < players.length; i++) {
            sortedPlayers[i] = players[index[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String players[] = {"John", "alice", "Bob", "ALICE"};

        int scores[] = {90, 95, 90, 95};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
        System.out.println(Arrays.toString(scores));
    }
}
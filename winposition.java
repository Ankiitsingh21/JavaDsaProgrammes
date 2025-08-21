public class winposition {
    public static void main(String[] args) {
        int[][] winPositions = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };

        int[] gameState = {2, 2, 2, 2, 2, 2, 2, 2, 2};

        for (int[] winPosition : winPositions) {
            int first = winPosition[0];
            int second = winPosition[1];
            int third = winPosition[2];

            System.out.println(first);
            System.out.println(second);
            System.out.println(third);
            System.out.println(gameState[first]);
            if (gameState[first] == gameState[second] && gameState[second] == gameState[third]) {
                System.out.println("Player " + gameState[first] + " wins!");
                break; // You can break the loop if a win is found
            }
        }
    }
}


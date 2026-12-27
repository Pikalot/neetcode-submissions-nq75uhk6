class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) queue.offer(new int[] {i, j, 0});
            }
        }

        while (!queue.isEmpty()) {
            int[] entry = queue.poll();

            for (int[] d : directions) {
                int i = entry[0] + d[0];
                int j = entry[1] + d[1];
                int dist = entry[2] + 1;

                if (
                    i < 0 ||
                    j < 0 ||
                    i > grid.length - 1 ||
                    j > grid[0].length - 1 ||
                    // grid[i][j] < dist ||
                    grid[i][j] != Integer.MAX_VALUE) continue;
                
                grid[i][j] = dist;
                queue.offer(new int[] {i, j, dist});
            }
        }
    }
}

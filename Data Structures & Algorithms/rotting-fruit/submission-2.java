class Solution {
    public int orangesRotting(int[][] grid) {
        int time = 0;
        Queue<int[]> queue = new LinkedList<>();
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int m = grid.length, n = grid[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) queue.offer(new int[] {i, j, 0});
            }
        }

        while (!queue.isEmpty()) {
            int[] o = queue.poll();
            time = o[2];

            for (int[] d : directions) {
                int i = o[0] + d[0];
                int j = o[1] + d[1];

                if (
                    i < 0 ||
                    j < 0 ||
                    i > m - 1 ||
                    j > n - 1 ||
                    grid[i][j] != 1
                ) continue;

                grid[i][j] = 2;
                queue.offer(new int[] {i, j, time + 1});
            }
        }

        for (int i = 0 ; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) return -1;
            }
        }
        return time;
    }
}


/**

    2   1   1
    
    0   1   1
    
    1   0   1

queue       0,1,1   2,1,1   1,2,1

rotting     2,2,0

*/
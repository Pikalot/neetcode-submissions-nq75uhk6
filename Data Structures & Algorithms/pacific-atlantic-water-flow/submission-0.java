class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
        int m = heights.length, n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            dfs(pacific, heights, i, 0, -1);
            dfs(atlantic, heights, i, n - 1, -1);
        }

        for (int j = 0; j < n; j++) {
            dfs(pacific, heights, 0, j, -1);
            dfs(atlantic, heights, m - 1, j, -1);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) res.add(List.of(i, j));
            }
        }
        return res;
    }

    private void dfs(boolean[][] visited, int[][] heights, int i, int j, int h) {
        if (visited[i][j] || heights[i][j] < h) return;

        visited[i][j] = true;
        h = heights[i][j];
        
        if (i > 0) dfs(visited, heights, i - 1, j, h);
        if (j > 0) dfs(visited, heights, i, j - 1, h);
        if (i < heights.length - 1) dfs(visited, heights, i + 1, j, h);
        if (j < heights[0].length - 1) dfs(visited, heights, i, j + 1, h);
    }
}

/**

    4   2   7   3   4
    p   p   pa  p   pa   
    7   4   6   4   7 
    pa  pa  pa  pa  pa
    6   3   5   3   6
    pa  a   a   a   a

*/
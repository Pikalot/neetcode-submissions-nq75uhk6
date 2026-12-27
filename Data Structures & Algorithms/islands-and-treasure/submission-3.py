class Solution:
    def islandsAndTreasure(self, grid: List[List[int]]) -> None:
        queue = deque()
        directions = ((1, 0), (-1, 0), (0, 1), (0, -1))
        m, n = len(grid), len(grid[0])

        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0:
                    queue.append((i, j, 0))
        
        while queue:
            entry = queue.popleft()
            
            for d in directions:
                i = entry[0] + d[0]
                j = entry[1] + d[1]
                
                if (
                    i < 0 or
                    j < 0 or
                    i > m - 1 or
                    j > n - 1 or
                    grid[i][j] != 2147483647
                ):
                    continue
                
                dist = entry[2] + 1
                grid[i][j] = dist
                queue.append((i, j, dist))
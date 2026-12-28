class Solution:
    def orangesRotting(self, grid: List[List[int]]) -> int:
        time = 0
        queue = deque()
        m,n = len(grid), len(grid[0])
        directions = ((1, 0), (-1, 0), (0, 1), (0, -1))

        for i in range(m):
            for j in range(n):
                if grid[i][j] == 2:
                    queue.append((i, j, 0))
        
        while queue:
            o = queue.popleft()

            for d in directions:
                i = o[0] + d[0]
                j = o[1] + d[1]
                time = o[2]

                if (
                    i < 0 or
                    j < 0 or
                    i > m - 1 or
                    j > n - 1 or
                    grid[i][j] != 1
                ):
                    continue
                
                grid[i][j] = 2
                queue.append((i, j, time + 1))
        
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    return -1
        
        return time
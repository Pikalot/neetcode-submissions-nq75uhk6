class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int[] memo = new int[numCourses];

        for (int[] pair : prerequisites) {
            map.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);
        }

        for (int course : map.keySet()) {
            Set<Integer> visited = new HashSet<>();
            for (int n : map.get(course)) {
                if (!dfs(memo, n, map)) return false;
            }
        }

        return true;
    }

    private boolean dfs(int[] memo, int course, Map<Integer, List<Integer>> adj) {
        if (memo[course] == 1) return false;
        if (memo[course] == 2) return true;
        
        memo[course] = 1;
        for (int n : adj.getOrDefault(course, Collections.emptyList())) {
            if (!dfs(memo, n, adj)) return false;
        }
        memo[course] = 2;
        
        return true;
    }
}


/**
   
    0 -> 1, 2
    d
         d
            d
    1 -> 3
    2 -> 3
    d
         d
    3 -> 4, 5
    d
        d
            d
    6 -> 0
    7 -> 0

visited 0, 1, 2, 3, 
target  
*/
class Solution {
    int idx = 0;

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] res = new int[numCourses];
        int[] state = new int[numCourses];
        Map<Integer, List<Integer>> graph = new HashMap<>();

        for (int[] pair : prerequisites) {
            graph.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);
        }

        for (int course : graph.keySet()) {
            if (!dfs(res, course, graph, state)) return new int[0];
        }

        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) res[idx++] = i;
        }
        
        return res;
    }

    private boolean dfs(int[] array, int c, Map<Integer, List<Integer>> graph, int[] state) {
        if (state[c] == 1) return false;
        if (state[c] == 2) return true;

        state[c] = 1;
        for (int adj : graph.getOrDefault(c, new ArrayList<>())) {
            if (!dfs(array, adj, graph, state)) return false;
        }

        state[c] = 2;
        array[idx++] = c;
        return true;
    }
}

/**
    0 -> 1
    d    d

state   0   1   2
        2   2   0

    1 ->    0, 2
    d       d  t 
    0 ->    1
    d       d
state   0   1   2
        1   1   2
*/

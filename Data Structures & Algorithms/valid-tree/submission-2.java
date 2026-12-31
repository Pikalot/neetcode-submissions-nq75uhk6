class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;
        
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Set<Integer> visited = new HashSet<>();

        for (int[] edge : edges) {
            graph.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            graph.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
        }

        if (!dfs(-1, 0, graph, visited)) return false;

        return visited.size() == n;
    }

    private boolean dfs(int p, int v, Map<Integer, List<Integer>> graph, Set<Integer> visited) {
        if (visited.contains(v)) return false;

        visited.add(v);
        for (int adj : graph.getOrDefault(v, new ArrayList<Integer>())) {
            if (adj == p) continue;
            if (!dfs(v, adj, graph, visited)) return false;
        }

        return true;
    }
}

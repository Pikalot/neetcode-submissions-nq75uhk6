/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;

        Map<Node, Node> visited = new HashMap<>();
        return dfs(visited, node);
        // return visited.get(node);
    }

    private Node dfs(Map<Node, Node> visited, Node node) {
        if (visited.containsKey(node)) return visited.get(node);

        Node clone = new Node(node.val);
        visited.put(node, clone);
        
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(dfs(visited, neighbor));
        }
        return clone;
    }
}

/**
    1 - 2 - 3
    1 -> 2
    2 -> 1, 3
    3 -> 2

map 1:1c    2:2c   

dfs 1   1 -> 2
    dfs 2   2 -> 1, 3
        dfs 1 (r)   dfs 3   3 -> 2

*/

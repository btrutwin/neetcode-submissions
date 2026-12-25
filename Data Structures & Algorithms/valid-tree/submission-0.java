class Solution {
    HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
    HashSet<Integer> visited = new HashSet<>();

    public boolean validTree(int n, int[][] edges) {
        // Initialize every node
        for (int i = 0; i < n; i++) {
            map.put(i, new ArrayList<>());
        }

        // Build undirected adjacency list
        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];

            map.get(a).add(b);
            map.get(b).add(a);
        }

        // Check for cycles starting from node 0
        if (!dfs(0, -1)) {
            return false;
        }

        // Check that all nodes are connected
        return visited.size() == n;
    }

    private boolean dfs(int current, int previous) {
        // Cycle detected
        if (visited.contains(current)) {
            return false;
        }

        visited.add(current);

        // Explore all neighbors
        for (int neighbor : map.get(current)) {
            if (neighbor == previous) {
                continue;
            }

            if (!dfs(neighbor, current)) {
                return false;
            }
        }

        return true;
    }
}
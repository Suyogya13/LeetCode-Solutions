class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        ArrayList<Integer> list = new ArrayList<>();
        visited[source] = true;
        list.add(source);
        int index = 0;
        while (index < list.size()) {
            int u = list.get(index);
            index++;
            if (u == destination) {
                return true;
            }
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    list.add(v);
                }
            }
        }
        return false;
    }
}
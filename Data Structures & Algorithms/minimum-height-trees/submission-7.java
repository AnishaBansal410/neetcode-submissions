
class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        if (n == 1) {
            return Arrays.asList(0);
        }

        List<List<Integer>> adj = new ArrayList<>();
        int[] degree = new int[n];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);

            degree[u]++;
            degree[v]++;
        }

        Queue<Integer> q = new ArrayDeque<>();

        // Add all leaves
        for (int i = 0; i < n; i++) {
            if (degree[i] == 1) {
                q.offer(i);
            }
        }

        int remaining = n;

        while (remaining > 2) {

            int size = q.size();
            remaining -= size;

            for (int i = 0; i < size; i++) {

                int leaf = q.poll();

                for (int next : adj.get(leaf)) {

                    degree[next]--;

                    if (degree[next] == 1) {
                        q.offer(next);
                    }
                }
            }
        }

        return new ArrayList<>(q);
    }
}

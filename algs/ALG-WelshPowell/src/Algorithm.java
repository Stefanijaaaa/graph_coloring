public class Algorithm extends ProjectAbstractAlgorithm {
    @Override
    protected Output execute(Input input) {
        int n = input.n;
        boolean[][] adj = input.adj;
        int[] colors = new int[n];
        int[] degree = new int[n];
        Integer[] order = new Integer[n];

        for (int v = 0; v < n; v++) {
            for (int u = 0; u < n; u++) {
                if (adj[v][u]) {
                    degree[v]++;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        java.util.Arrays.sort(order, new java.util.Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                return degree[b] - degree[a];
            }
        });

        for (int i = 0; i < n; i++) {
            int v = order[i];
            boolean[] used = new boolean[n + 1];
            for (int u = 0; u < n; u++) {
                if (adj[v][u] && colors[u] > 0) {
                    used[colors[u]] = true;
                }
            }
            int c = 1;
            while (used[c]) {
                c++;
            }
            colors[v] = c;
        }

        return new Output(colors);
    }
}

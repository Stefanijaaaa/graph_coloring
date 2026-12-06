public class Algorithm extends ProjectAbstractAlgorithm {

    @Override
    protected Output execute(Input input) {
        int n = input.n;
        boolean[][] adj = input.adj;
        int[] colors = new int[n];
        int[] saturation = new int[n];
        int[] degree = new int[n];
        boolean[] colored = new boolean[n];
        boolean[][] colorUsedByNeighbor = new boolean[n][n + 1];

        for (int v = 0; v < n; v++)
            for (int u = 0; u < n; u++)
                if (adj[v][u]) degree[v]++;

        for (int step = 0; step < n; step++) {
            int best = -1;
            for (int v = 0; v < n; v++) {
                if (colored[v]) continue;
                if (best == -1) best = v;
                else if (saturation[v] > saturation[best]) best = v;
                else if (saturation[v] == saturation[best] && degree[v] > degree[best]) best = v;
            }

            boolean[] used = new boolean[n + 1];
            for (int u = 0; u < n; u++)
                if (adj[best][u] && colors[u] > 0)
                    used[colors[u]] = true;
            int c = 1;
            while (used[c]) c++;
            colors[best] = c;
            colored[best] = true;

            for (int u = 0; u < n; u++)
                if (adj[best][u] && !colored[u] && !colorUsedByNeighbor[u][c]) {
                    colorUsedByNeighbor[u][c] = true;
                    saturation[u]++;
                }
        }

        return new Output(colors);
    }
}

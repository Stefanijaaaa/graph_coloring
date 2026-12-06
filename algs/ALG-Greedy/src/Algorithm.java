public class Algorithm extends ProjectAbstractAlgorithm {
    
    @Override
    protected Output execute(Input input) {
        int n = input.n;
        boolean[][] adj = input.adj;
        int[] colors = new int[n];
        
        for (int v = 0; v < n; v++) {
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

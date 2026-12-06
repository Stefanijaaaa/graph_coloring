public class Algorithm extends ProjectAbstractAlgorithm {
    @Override
    protected Output execute(Input input) {
    int n = input.n;                      // number of vertices in the graph
    boolean[][] adj = input.adj;          // adjacency matrix: adj[u][v] is true if u and v are connected
    int[] colors = new int[n];            // the color given to each vertex (0 means not colored yet)
    int[] degree = new int[n];            // how many neighbors each vertex has
    boolean[] inU = new boolean[n];       // inU[u] is true if u is still available for the current color
    boolean[] inW = new boolean[n];       // inW[u] is true if u is blocked from the current color
    int[] score = new int[n];             // for each available vertex, how many of its neighbors are already blocked
    int c = 0;                            // the current color number (starts at 0, becomes 1 for the first color)
    int uncolored = n;                    // how many vertices still need a color (starts as all of them)
    //calculating the degree of each vertex
        for (int u = 0; u < n; u++) {
            for (int v = 0; v < n; v++) {
                if (adj[u][v]) {
                    degree[u]++;
                }
            }
        }
	//so when not all of them are colored
	while (uncolored > 0) {
	    //taking the next color
	    c = c + 1;
	    //how many vertices are available for coloring
	    int uCount = 0;
	    //go through every vertex and set up the sets for this new color
	    for (int u = 0; u < n; u++) {
		//if uncolored, it's available for this color
		if (colors[u] == 0) {
		    //put it in U (available)
		    inU[u] = true; 
		    //count it as available   
		    uCount++;         
		} else {
		    //already colored, so not available
		    inU[u] = false;   
		}
		//nobody is blocked yet for this color
		inW[u] = false;      
		//reset the score for this color 
		score[u] = 0;         
	    }
            //looking for the vertex w most neighbours to color
            int best = -1;
            for (int u = 0; u < n; u++) {
                if (inU[u]) {
                    if (best == -1) best = u;
                    else if (degree[u] > degree[best]) best = u;
                }
            }
            //colored it so removing it from uncolored
            colors[best] = c;
            inU[best] = false;
            uCount--;
            uncolored--;
            for (int u = 0; u < n; u++) {
            	//if the current vertex borders the best vertex
                if (adj[u][best] && inU[u]) {
                    //we can't color it, put it in the non colorable group
                    inU[u] = false;
                    inW[u] = true;
                    uCount--;
                    for (int w = 0; w < n; w++) {
                        if (adj[u][w] && inU[w]) {
                            //updating the score for most constrained vertex
                            score[w]++;
                        }
                    }
                }
            }
            //so while we still have more vertices to color
            while (uCount > 0) {
                int bestVertex = -1;
                int bestScore = -1;
                for (int u = 0; u < n; u++) {
                    if (inU[u] && score[u] > bestScore) {
                        bestScore = score[u];
                        bestVertex = u;
                    }
                }
                if (bestVertex == -1) break;
                colors[bestVertex] = c;
                inU[bestVertex] = false;
                uCount--;
                uncolored--;
                for (int v = 0; v < n; v++) {
                    if (adj[bestVertex][v] && inU[v]) {
                        inU[v] = false;
                        inW[v] = true;
                        uCount--;
                        for (int w = 0; w < n; w++) {
                            if (adj[v][w] && inU[w]) {
                                score[w]++;
                            }
                        }
                    }
                }
            }
        }
        return new Output(colors);
    }
}

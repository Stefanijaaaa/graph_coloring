public class Algorithm extends ProjectAbstractAlgorithm {
    
    @Override
    protected Output execute(Input input) {
        int n = input.n;
        int[] colors = new int[n];
        for (int i = 0; i < n; i++) {
            colors[i] = 1;
        }
        return new Output(colors);
    }
}

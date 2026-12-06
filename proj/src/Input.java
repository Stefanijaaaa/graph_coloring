import si.fri.algator.execute.AbstractInput;

public class Input extends AbstractInput {
    public int n;
    public boolean[][] adj;
    
    public Input() {}
    
    public Input(int n, boolean[][] adj) {
        this.n = n;
        this.adj = adj;
    }
    
    @Override
    public String toString() {
        return super.toString() + ", n=" + n;
    }
}

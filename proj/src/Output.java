import si.fri.algator.execute.AbstractOutput;

public class Output extends AbstractOutput {
    public int[] colors;
    
    public Output() {}
    
    public Output(int[] colors) {
        this.colors = colors;
    }
    
    @Override
    public String toString() {
        if (colors == null) return super.toString() + ", no colors";
        StringBuilder sb = new StringBuilder();
        for (int c : colors) sb.append(c).append(" ");
        return super.toString() + ", colors: " + sb.toString().trim();
    }
}

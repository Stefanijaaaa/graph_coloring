import java.util.Random;
import si.fri.algator.entities.Variables;
import static si.fri.algator.execute.AbstractTestCase.PROPS;
import si.fri.algator.execute.AbstractTestCaseGenerator;
import si.fri.algator.global.ErrorStatus;
public class TestCaseGenerator_Type0 extends AbstractTestCaseGenerator {
    
    @Override
    public TestCase generateTestCase(Variables generatingParameters) {
        int n = generatingParameters.getVariable("N", 0).getIntValue();
        double p = generatingParameters.getVariable("P", 0.5).getDoubleValue();
        int seed = generatingParameters.getVariable("SEED", 3).getIntValue();
        
        if (n < 1) {
            ErrorStatus.setLastErrorMessage(ErrorStatus.ERROR, "N too small");
            return null;
        }
        
        Random rng = new Random(seed);
        boolean[][] adj = new boolean[n][n];
        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (rng.nextDouble() < p) {
                    adj[i][j] = true;
                    adj[j][i] = true;
                }
            }
        }
        
        TestCase testCase = new TestCase();
        testCase.setInput(new Input(n, adj));
        
        Variables testcaseParameters = new Variables(generatingParameters);
        testcaseParameters.addProperty(PROPS, "Type", "Type0");
        testCase.getInput().setParameters(testcaseParameters);
        
        return testCase;
    }
}

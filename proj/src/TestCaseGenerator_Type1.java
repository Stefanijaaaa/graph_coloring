import java.io.File;
import java.util.Scanner;
import si.fri.algator.entities.EVariable;
import si.fri.algator.entities.Variables;
import static si.fri.algator.execute.AbstractTestCase.PROPS;
import si.fri.algator.execute.AbstractTestCaseGenerator;
import si.fri.algator.global.ErrorStatus;

public class TestCaseGenerator_Type1 extends AbstractTestCaseGenerator {
    @Override
    public TestCase generateTestCase(Variables generatingParameters) {
        String commonResourcesPath = getCommonResourcesPath(generatingParameters);
        String filename = generatingParameters.getVariable("Filename", "").getStringValue();
        int n = 0;
        boolean[][] adj = null;
        String testFile = commonResourcesPath + File.separator + filename;
        try {
            Scanner sc = new Scanner(new File(testFile));
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty() || line.startsWith("c")) continue;
                String[] parts = line.split("\\s+");
                if (parts[0].equals("p")) {
                    n = Integer.parseInt(parts[2]);
                    adj = new boolean[n][n];
                } else if (parts[0].equals("e")) {
                    int u = Integer.parseInt(parts[1]) - 1;
                    int v = Integer.parseInt(parts[2]) - 1;
                    adj[u][v] = true;
                    adj[v][u] = true;
                }
            }
            sc.close();
        } catch (Exception e) {
            ErrorStatus.setLastErrorMessage(ErrorStatus.ERROR, "Error reading file " + testFile);
            return null;
        }
        TestCase testCase = new TestCase();
        testCase.setInput(new Input(n, adj));
        Variables testcaseParameters = new Variables(generatingParameters);
        testcaseParameters.addVariable(new EVariable("N", n));
        testcaseParameters.addProperty(PROPS, "Type", "Type1");
        testcaseParameters.addProperty(PROPS, "Filename", filename);
        testCase.getInput().setParameters(testcaseParameters);
        return testCase;
    }
}

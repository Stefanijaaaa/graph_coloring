import si.fri.algator.execute.AbstractIndicatorTest;

public class IndicatorTest_IsValid extends AbstractIndicatorTest<TestCase, Output> {
  @Override
  public Object getValue(TestCase testCase, Output algorithmOutput) {
    int n = testCase.getInput().n;
    boolean[][] adj = testCase.getInput().adj;
    int[] colors = algorithmOutput.colors;

    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        if (adj[i][j] && colors[i] == colors[j]) {
          return "NOK";
        }
      }
    }
    return "OK";
  }
}

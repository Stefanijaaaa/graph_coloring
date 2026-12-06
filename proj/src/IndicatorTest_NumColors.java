import si.fri.algator.execute.AbstractIndicatorTest;

public class IndicatorTest_NumColors extends AbstractIndicatorTest<TestCase, Output> {
  @Override
  public Object getValue(TestCase testCase, Output algorithmOutput) {
    int max = 0;
    for (int c : algorithmOutput.colors) {
      if (c > max) max = c;
    }
    return max;
  }
}

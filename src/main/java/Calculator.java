public class Calculator {
  public int add(int a, int b) { return a + b; }
  public int div(int a, int b) { return a / b; }
  public boolean same(String a, String b) {
    try { return a == b; } catch (Exception e) { }
    return false;
  }
}

package application;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 */
public class CalcModel implements Calculator {
  
  RevPolishCalc postfix = new RevPolishCalc();
  StandardCalc standard = new StandardCalc();
  
  @Override
  public float evaluate(String expression, Boolean infix) 
      throws InvalidExpression, BadTypeException, EmptyStackException {
    float answer = 0;
    if (infix == false) {
      answer = postfix.evaluate(expression, infix);
    } else {
      answer = standard.evaluate(expression, infix);
    }
    return answer;
  }
}

package application;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 * 
 * @author zlac358
 */
public class CalcModel implements Calculator {

  RevPolishCalc postfix = new RevPolishCalc();
  StandardCalc standard = new StandardCalc();

  /**
   * Evaluates expression passed through. Calculation is carried out in Reverse Polish or Standard.
   *
   * @param expression the question to be answered
   * @param infix how to evaluate the question: true means infix, false means reverse polish
   * @return the calculated value
   * @throws InvalidExpression when the expression cannot be evaluated
   * @throws EmptyStackException when stack used to store values is empty
   * @throws BadTypeException when wrong data types are used
   */
  @Override
  public float evaluate(String expression, Boolean infix)
      throws InvalidExpression, BadTypeException, EmptyStackException {
    float answer = 0;

    // checks calculation type before calling the necessary function
    if (infix == false) {
      answer = postfix.evaluate(expression, infix);
    } else {
      answer = standard.evaluate(expression, infix);
    }

    return answer;
  }
}

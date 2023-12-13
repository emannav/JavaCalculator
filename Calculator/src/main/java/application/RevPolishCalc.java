package application;

import java.util.Scanner;

/**
 * Evaluates an expression in Reverse Polish Notation.
 * 
 * @author zlac358
 */
public class RevPolishCalc implements Calculator {


  /**
   * Evaluates postfix/reverse polish calculation.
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
    NumStack numbers = new NumStack();
    float result = 0;
    String tempString;

    expression = expression.trim();
    Scanner scanner = new Scanner(expression);

    // delimiter allows scanner to separate the string expression by the spaces
    scanner.useDelimiter(" ");

    // assuming all input is valid
    // if only one number is passed in without a proper expression it will be returned unchanged
    if (expression.length() == 1) {
      result = Float.parseFloat(expression);
    }

    // loop goes through the whole string expression
    while (scanner.hasNext()) {
      tempString = scanner.next();

      // if value is not a symbol, assume it is numeric and push to NumStack object
      if (Symbol.findValue(tempString) == null) {
        numbers.push(Float.parseFloat(tempString));

        // else carry out calculation according to the operator
      } else {
        result = numbers.pop().getValue();

        switch (tempString) {
          case "+":
            result += numbers.pop().getValue();
            break;
          case "-":
            result = numbers.pop().getValue() - result;
            break;
          case "*":
            result *= numbers.pop().getValue();
            break;
          case "/":
            result = numbers.pop().getValue() / result;
            break;

          // assumes expression fully parsed, closes scanner object before returning
          default:
            scanner.close();
            return result;
        }

        // pushes result to stack
        // in case there is further calculation after first operator is done computing
        numbers.push(result);
      }
    }

    scanner.close();
    return result;
  }

}

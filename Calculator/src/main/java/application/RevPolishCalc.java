package application;

import java.util.Scanner;

public class RevPolishCalc implements Calculator {

  @Override
  public float evaluate(String expression, Boolean infix)
      throws InvalidExpression, BadTypeException, EmptyStackException {
    NumStack numbers = new NumStack();
    Scanner scanner = new Scanner(expression);
    float result = 0;
    String tempString;

    // delimiter allows scanner to separate the string expression by the spaces
    scanner.useDelimiter(" ");

    if (expression.length() == 1) {
      result = Float.parseFloat(expression);
    }

    // loop goes through the whole string expression
    while (scanner.hasNext()) {
      tempString = scanner.next();

      // if value is not a symbol
      if (!Symbol.findValue(tempString)) {
        numbers.push(Float.parseFloat(tempString));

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
          default:
            return result;
        }
      }
    }
    
    scanner.close();
    return result;
  }

}

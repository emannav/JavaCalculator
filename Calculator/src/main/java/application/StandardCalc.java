package application;

import java.util.Scanner;

/**
 * Evaluates expression in infix/standard notation.
 * 
 * @author zlac358
 */
public class StandardCalc implements Calculator {

  /**
   * Evaluates infix/standard calculation.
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
    OpStack values = new OpStack();
    RevPolishCalc rpCalc;
    String rpn = "";
    String temp;
    Scanner scanner = new Scanner(expression);
    float result = 0;

    // delimiter allows scanner to separate the string expression by the spaces
    scanner.useDelimiter(" ");

    // assuming all input is valid
    // if only one number is passed in without a proper expression it will be returned unchanged
    if (expression.length() == 1) {
      result = Float.parseFloat(expression);
      
    } else {
      
      while (scanner.hasNext()) {
        temp = scanner.next();

        // if temp is not a symbol, assume numeric
        // append to rpn expression string
        if (Symbol.findValue(temp) == null) {
          rpn += temp + " ";

          // push opening bracket onto OpStack
        } else if (Symbol.findValue(temp) == Symbol.LEFT_BRACKET) {
          values.push(Symbol.findValue(temp));

          // pop from stack till opening brackets to allow brackets to be calculated
        } else if (Symbol.findValue(temp) == Symbol.RIGHT_BRACKET) {

          while (values.top().getSymbol() != Symbol.LEFT_BRACKET) {
            rpn += values.pop().getSymbol().getValue() + " ";
          }

          // pop opening bracket from stack
          values.pop();

          // push non-bracket symbols to stack
        } else {
          values.push(Symbol.findValue(temp));
        }

      }

      // pop from stack until stack is empty
      while (values.size() != 0) {
        
        //add popped values to rpn
        rpn += values.pop().getSymbol().getValue() + " ";
      }
      
      //initialise rpCalc and evaluate parsed expression
      rpCalc = new RevPolishCalc();
      result = rpCalc.evaluate(rpn, false);
    }
    
    //scanner closed before returning result
    scanner.close();
    return result;
  }

}

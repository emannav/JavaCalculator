package application;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class TestRevPolishCalc {
  RevPolishCalc rpn;

  // Test 1
  @BeforeEach
  public void setup() {
    rpn = new RevPolishCalc();
  }

  // Test 2
  @Test
  void testSingleNumber() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("5", false), 5f, "5 + 0 = 5.");
  }

  // Test 3
  @Test
  void testSimpleAddition() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("5 1 +", false), 6, "expression returns incorrect result.");
  }

  // Test 4
  @Test
  void testSimpleSubtraction() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("1 5 -", false), -4, "expression returns incorrect result.");
  }

  // Test 5
  @Test
  void testReverseSubtraction() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("5 1 -", false), 4, "expression returns incorrect result.");
  }

  // Test 6
  @Test
  void testSimpleMultiplication() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("5 5 *", false), 25, "expression returns incorrect result.");
  }

  // Test 7
  @Test
  void testSimpleDivision() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("5 5 /", false), 1, "expression returns incorrect result.");
  }

  // SORT OUT COMPLEX EXPRESSIONS

  // Test 8
  @Test
  void testAddThenSubtract() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("5 4 + 3 -", false), 6, "expression returns incorrect result.");
  }

  // Test 9
  @Test
  void testMultipleThenDivide() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("5 5 * 2 /", false), 12.5, "expression returns incorrect result.");
  }

  // Test 10
  @Test
  void testMixedCalculations() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("2 4 3 13 - + / 3 *", false), -1, "expression returns incorrect.");
  }

  // Test 11
  @Test
  void testExtraWhitespaces() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(rpn.evaluate("   5 7 +   ", false), 12, "expression returns incorrect result.");
  }
}

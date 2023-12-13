package application;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class TestStandardCalc {
  StandardCalc stc;
  
  // Test 1
  @BeforeEach
  void setup() {
    stc = new StandardCalc();
  }

  // Test 2
  @Test
  void testSingleNumber() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(stc.evaluate("5", true), 5, "5 + 0 = 5.");
  }
  
  // Test 3
  @Test
  void testAddition() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(stc.evaluate("5 + 1", true), 6, "expression returns incorrect result.");
  }
  
  // Test 4
  @Test
  void testSubtraction() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(stc.evaluate("7 - 2", true), 5, "expression returns incorrect result.");
  }
  
  // Test 5
  @Test
  void testMultiplication() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(stc.evaluate("5 * 5", true), 25, "expression returns incorrect result.");
  }
  
  // Test 6
  @Test
  void testDivision() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(stc.evaluate("5 / 5", true), 1, "expression returns incorrect result.");
  }
  
  // Test 7
  @Test
  void testBrackets() throws InvalidExpression, BadTypeException, EmptyStackException {
    assertEquals(stc.evaluate("( 3 * 4 ) - ( 7 + 3 )", true), 2, "expression returns incorrect.");
  }

  // TESTING AND IMPLEMENTATION OF PRECEDENCE/BODMAS CALCULATIONS PENDING...
}

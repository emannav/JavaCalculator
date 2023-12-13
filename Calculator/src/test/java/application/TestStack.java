package application;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import application.BadTypeException;
import application.EmptyStackException;
import application.Entry;
import application.Stack;
import application.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStack {
  public Stack cs;
  public float numberType = 7;
  public Symbol symbolType = Symbol.PLUS;
  public String stringType = "Example";

  // Test 1
  // Test 3 - changed to BeforeEach
  @BeforeEach
  public void setup() {
    cs = new Stack();
  }

  // Test 2
  @Test
  void testSize() {
    assertEquals(cs.size(), 0, "Test that a new stack has size 0.");
  }

  // Test 4 - before ArrayList implementation.
  // Test 9 - changed push data to Entry(float)
  @Test
  void testPushFloat() {
    cs.push(new Entry(numberType));
    assertEquals(cs.size(), 1, "Test that push increases the size of stack.");
  }

  // Test 13 - added after first submission; string type was not previously tested.
  @Test
  void testPushStr() {
    cs.push(new Entry(stringType));
    assertEquals(cs.size(), 1, "Test that push increases the size of stack.");
  }

  // Test 14 - added after first submission; symbol type was not previously tested.
  @Test
  void testPushSymbol() {
    cs.push(new Entry(symbolType));
    assertEquals(cs.size(), 1, "Test that push increases the size of stack.");
  }

  // Test 5 - before ArrayList implementation, also works after.
  @Test
  void testEmptyPop() {
    assertThrows(EmptyStackException.class, () -> cs.pop(), "You cannot pop from an empty stack.");
  }

  // Test 6
  @Test
  void testPushThenPopFloat() throws EmptyStackException, BadTypeException {
    cs.push(new Entry(numberType));
    assertEquals(cs.pop().getValue(), 7, "Pushing a seven then popping, should return 7.");
    assertEquals(cs.size(), 0, "Pushing a value then popping it should empty the stack.");
  }
  
  //Test 14 - added after first submission
  @Test
  void testPushThenPopString() throws BadTypeException, EmptyStackException {
    cs.push(new Entry(stringType));
    assertEquals(cs.pop().getString(), "Example", "Popping should return data from the stack.");
  }
  
  //Test 15 - added after first submission
  @Test
  void testPushThenPopSymbol() throws BadTypeException, EmptyStackException {
    cs.push(new Entry(symbolType));
    assertEquals(cs.pop().getSymbol(), Symbol.PLUS, "Popping should return correct data.");
  }

  // Test 12 - added after first submission to separate mixed tests
  @Test
  void testPushPopPop() throws BadTypeException, EmptyStackException {
    cs.push(new Entry(numberType));
    assertEquals(cs.pop().getValue(), 7, "Pushing a seven then popping, should return 7.");
    assertEquals(cs.size(), 0, "Pushing a value then popping it should empty the stack.");
    assertThrows(EmptyStackException.class, () -> cs.pop(),
        "Push, pop, pop should throw ad exception.");
  }

  // Test 7
  // Test 9 - changed stack entries to Entry type.
  @Test
  void testPushTwice() throws EmptyStackException, BadTypeException {
    cs.push(new Entry(numberType));
    cs.push(new Entry((float) 19));
    assertEquals(cs.size(), 2, "Pushing two values should increase stack size accordinglyy.");
  }

  // Test 8
  @Test
  void testTop() throws BadTypeException, EmptyStackException {
    cs.push(new Entry(numberType));
    assertEquals(cs.top().getValue(), 7, "Top after pushing 5 should return 5.");
    assertEquals(cs.size(), 1, "Push then top should not reduce size of stack.");
  }

  // Test 10
  @Test
  void testEmptyTop() throws EmptyStackException {
    assertThrows(EmptyStackException.class, () -> cs.top(), "Cannot top empty stack.");
  }

  // Test 11
  @Test
  void testExtensivePushAndPop() throws BadTypeException, EmptyStackException {

    // pushes a 1000 values onto stack
    for (int i = 1; i <= 1000; i++) {
      cs.push(new Entry((float) i));
    }
    assertEquals(cs.size(), 1000);
    assertEquals(cs.top().getValue(), 1000);

    // pops 999 values from stack
    for (int i = 1; i <= 999; i++) {
      cs.pop();
    }
    assertEquals(cs.size(), 1);
    assertEquals(cs.top().getValue(), 1);

    // attempts to pop after emptying stack
    cs.pop();
    assertThrows(EmptyStackException.class, () -> cs.pop());
  }

}

package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
  void testPush() {
    cs = new Stack();
    cs.push(new Entry(numberType));
    assertEquals(cs.size(), 1, "Test that push increases the size of stack.");
  }

  // Test 5 - before ArrayList implementation, also works after.
  @Test
  void testEmptyPop() {
    assertThrows(EmptyStackException.class, () -> cs.pop(), "You cannot pop from an empty stack.");
  }

  // Test 6
  @Test
  void testPushThenPop() throws EmptyStackException, BadTypeException {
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
    assertEquals(cs.pop().getValue(), 19, "Order of actions must return last value first.");
    assertEquals(cs.pop().getValue(), 7,
        "Pushing twice then popping twice should return the first value pushed.");
    assertEquals(cs.size(), 0, "The order of methods should lead to an empty stack.");
    assertThrows(EmptyStackException.class, () -> cs.pop(),
        "Pushing twice then popping thrice should throw an exception.");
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
    Stack larger = new Stack();

    // pushes a 1000 values onto stack
    for (int i = 1; i <= 1000; i++) {
      larger.push(new Entry((float) i));
    }
    assertEquals(larger.size(), 1000);
    assertEquals(larger.top().getValue(), 1000);

    // pops 999 values from stack
    for (int i = 1; i <= 999; i++) {
      larger.pop();
    }
    assertEquals(larger.size(), 1);
    assertEquals(larger.top().getValue(), 1);

    // attempts to pop after emptying stack
    larger.pop();
    assertThrows(EmptyStackException.class, () -> larger.pop());
  }

}

package application;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import application.BadTypeException;
import application.EmptyStackException;
import application.OpStack;
import application.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestOpStack {
  public OpStack newOp;
  
  //Test 1
  @BeforeEach
  public void setup() {
    newOp = new OpStack();
  }
  
  //Test 2
  @Test
  void testSize() {
    assertEquals(newOp.size(), 0, "Test a new opStack has size 0.");
  }
  
  //Test 3
  @Test
  void testPush() {
    newOp.push(Symbol.PLUS);
    assertEquals(newOp.size(), 1, "Pushing a value should increase size to 1.");
  }
  
  //Test 4
  @Test
  void testEmptyPop() throws EmptyStackException {
    assertThrows(EmptyStackException.class, () -> newOp.pop(), "Cannot pop from an empty stack.");
  }
  
  //Test 5
  @Test
  void testPushThenPop() throws BadTypeException, EmptyStackException {
    newOp.push(Symbol.PLUS);
    assertEquals(newOp.pop().getSymbol(), Symbol.PLUS, "Push then pop should return pushed value.");
  }
  
  //Test 6
  @Test
  void testPushTwice() {
    newOp.push(Symbol.PLUS);
    newOp.push(Symbol.DIVIDE);
    assertEquals(newOp.size(), 2, "Pushing twice to stack should return size as 2.");
  }
  
  //Test 7
  @Test
  void testEmptyTop() {
    assertThrows(EmptyStackException.class, () -> newOp.top(), "Cannot get top from empty stack.");
  }
  
  //Test 8
  @Test
  void testTop() throws BadTypeException, EmptyStackException {
    newOp.push(Symbol.DIVIDE);
    assertEquals(newOp.top().getSymbol(), Symbol.DIVIDE, "Cannot get top from empty stack.");
    assertEquals(newOp.size(), 1, "Top should not change size of stack.");
  }

}

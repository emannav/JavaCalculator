package application;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import application.BadTypeException;
import application.EmptyStackException;
import application.NumStack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestNumStack {
  public NumStack newNum;
  
  //Test 1
  @BeforeEach
  public void setup() {
    newNum = new NumStack();
  }
  
  //Test 2
  @Test
  void testSize() {
    assertEquals(newNum.size(), 0, "Test a new numStack has size 0.");
  }
  
  //Test 3
  @Test
  void testPush() {
    newNum.push(3f);
    assertEquals(newNum.size(), 1, "Pushing a value should increase size to 1.");
  }
  
  //Test 4
  @Test
  void testEmptyPop() throws EmptyStackException {
    assertThrows(EmptyStackException.class, () -> newNum.pop(), "Cannot pop from an empty stack.");
  }
  
  //Test 5
  @Test
  void testPushThenPop() throws BadTypeException, EmptyStackException {
    newNum.push(3f);
    assertEquals(newNum.pop().getValue(), 3, "Push then pop should return pushed value.");
  }
  
  //Test 6
  @Test
  void testPushTwice() {
    newNum.push(3f);
    newNum.push(15f);
    assertEquals(newNum.size(), 2, "Pushing twice to stack should return size as 2.");
  }
  
  //Test 7
  @Test
  void testEmptyTop() {
    assertThrows(EmptyStackException.class, () -> newNum.top(), "Cannot get top from empty stack.");
  }
  
  //Test 8
  @Test
  void testTop() throws BadTypeException, EmptyStackException {
    newNum.push(3f);
    assertEquals(newNum.top().getValue(), 3, "Cannot get top from empty stack.");
    assertEquals(newNum.size(), 1, "Top should not change size of stack.");
  }

}

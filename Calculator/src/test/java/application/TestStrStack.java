package application;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import application.BadTypeException;
import application.EmptyStackException;
import application.StrStack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStrStack {
  public StrStack newStr;
  
  //Test 1
  @BeforeEach
  public void setup() {
    newStr = new StrStack();
  }
  
  //Test 2
  @Test
  void testSize() {
    assertEquals(newStr.size(), 0, "Test a new strStack has size 0.");
  }
  
  //Test 3
  @Test
  void testPush() {
    newStr.push("Hello");
    assertEquals(newStr.size(), 1, "Pushing a value should increase size to 1.");
  }
  
  //Test 4
  @Test
  void testEmptyPop() throws EmptyStackException {
    assertThrows(EmptyStackException.class, () -> newStr.pop(), "Cannot pop from an empty stack.");
  }
  
  //Test 5
  @Test
  void testPushThenPop() throws BadTypeException, EmptyStackException {
    newStr.push("Hello");
    assertEquals(newStr.pop().getString(), "Hello", "Push then pop should return pushed value.");
  }
  
  //Test 6
  @Test
  void testPushTwice() {
    newStr.push("Hello");
    newStr.push("xyz");
    assertEquals(newStr.size(), 2, "Pushing twice to stack should return size as 2.");
  }
  
  //Test 7
  @Test
  void testEmptyTop() {
    assertThrows(EmptyStackException.class, () -> newStr.top(), "Cannot get top from empty stack.");
  }
  
  //Test 8
  @Test
  void testTop() throws BadTypeException, EmptyStackException {
    newStr.push("xyz");
    assertEquals(newStr.top().getString(), "xyz", "Cannot get top from empty stack.");
    assertEquals(newStr.size(), 1, "Top should not change size of stack.");
  }

}

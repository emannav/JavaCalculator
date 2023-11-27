import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import application.Stack;
import application.numStack;

class TestNumStack {
  public numStack newNum;
  
  //Test 1
  @BeforeEach
  public void setup() {
    newNum = new numStack();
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
  void testEmptyPop() {
    assertThrows(EmptyStackException.class, () -> newNum.pop(), "You cannot pop from an empty stack.");
  }
  
  //Test 5
  @Test
  void testPushThenPop() {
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

}

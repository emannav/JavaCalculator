package application;

/**
 * Stores float values in custom Stack.
 * 
 * @author zlac358
 */
public class NumStack {

  Stack numStack = new Stack();

  /**
   * Gets the size of stack.
   * 
   * @return size Number of values currently in the stack.
   */
  public Integer size() {
    return numStack.size();
  }

  /**
   * Pushes values into stack.
   * 
   * @param f Data to be added to stack.
   */
  public void push(float f) {
    numStack.push(new Entry(f));
  }

  /**
   * Returns data from stack and removes it from the stack.
   * 
   * @return value being removed from stack.
   * @throws EmptyStackException when pop is attempted on an empty stack.
   */
  public Entry pop() throws EmptyStackException {
    return numStack.pop();
  }

  /**
   * Gets data at the top of stack.
   * 
   * @return Data at the top of the stack.
   * @throws EmptyStackException when method is called on an empty stack.
   */
  public Entry top() throws EmptyStackException {
    return numStack.top();
  }


}

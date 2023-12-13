package application;

/**
 * Stores String values in custom Stack.
 * 
 * @author zlac358
 */
public class StrStack {
  
  Stack strStack = new Stack();
  
  /**
   * Gets the size of stack.
   * 
   * @return size Number of values currently in the stack.
   */
  public Integer size() {
    return strStack.size();
  }
  
  /**
   * Pushes data into stack.
   * 
   * @param s Data to be added to stack.
   */
  public void push(String s) {
    strStack.push(new Entry(s));
  }
  
  /**
   * Returns data from stack and removes it from the stack.
   * 
   * @return value being removed from stack.
   * @throws EmptyStackException when pop is attempted on an empty stack.
   */
  public Entry pop() throws EmptyStackException {
    return strStack.pop();
  }
  
  /**
   * Gets data at the top of stack.
   * 
   * @return Data at the top of the stack.
   * @throws EmptyStackException when method is called on an empty stack.
   */
  public Entry top() throws EmptyStackException {
    return strStack.top();
  }

}

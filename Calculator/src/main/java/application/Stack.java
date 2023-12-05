package application;

import java.util.ArrayList;

/**
 * Stores Entry values in an ArrayList.
 * 
 * @author zlac358
 */
public class Stack {

  private int size = 0;
  private ArrayList<Entry> entries = new ArrayList<Entry>();

  /**
   * Gets the size of stack.
   * 
   * @return size Number of values currently in the stack.
   */
  public int size() {
    return size;
  }

  /**
   * Pushes Entry type data into stack.
   * 
   * @param i Data to be added to stack.
   */
  public void push(Entry i) {
    entries.add(i);
    size++;
  }

  /**
   * Pops data from Stack and removes it from the stack.
   * 
   * @return Value at the top of stack.
   * @throws EmptyStackException when pop is attempted on an empty stack.
   */
  public Entry pop() throws EmptyStackException {
    if (size == 0) {
      throw new EmptyStackException("Cannot pop from an empty stack.");
    }
    size--;
    return entries.remove(size);
  }

  /**
   * Gets data at the top of stack.
   * 
   * @return Data at the top of the stack.
   * @throws EmptyStackException when method is called on an empty stack.
   */
  public Entry top() throws EmptyStackException {
    if (size == 0) {
      throw new EmptyStackException("Cannot get top from empty stack.");
    }
    return entries.get(size - 1);
  }

}

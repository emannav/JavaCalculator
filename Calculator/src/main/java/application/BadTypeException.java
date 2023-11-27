package application;

/**
 * Creates a custom Exception for handling incorrect data type.
 * 
 * @author zlac358
 */
public class BadTypeException extends Exception {

  private static final long serialVersionUID = 1L;

  /**
   * Makes a call to the super constructor for custom error message.
   * 
   * @param s Message for when Exception is thrown in Entry class.
   */
  public BadTypeException(String s) {
    super(s);
  }

}

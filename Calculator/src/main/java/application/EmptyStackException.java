package application;

/**
 * Overrides built-in EmptyStackException to work for custom Stack class.
 * 
 * @author zlac358
 */
public class EmptyStackException extends Exception {

  private static final long serialVersionUID = 1L;

  /**
   * Calls to super constructor for Exception class.
   * 
   * @param str Custom message for when exception is thrown.
   */
  public EmptyStackException(String str) {
    super(str);
  }

}

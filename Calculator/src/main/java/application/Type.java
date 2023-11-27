package application;

/**
 * Enumerated Type values for Entry class.
 * 
 * @author zlac358
 */
public enum Type {
  STRING("String"), NUMBER("Number"), SYMBOL("Symbol"), INVALID("Invalid");

  private String type;

  /**
   * Initialises string arguments for each enumerated Type.
   * 
   * @param t String value for each permissible data type.
   */
  Type(String t) {
    this.type = t;
  }

  /**
   * Overrides default toString method.
   *
   * @return type Word labelling each specific data type.
   */
  public String toString() {
    return type;
  }

}

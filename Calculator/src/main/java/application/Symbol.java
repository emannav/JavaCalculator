package application;


/**
 * Enumerated values for calculator symbols.
 * 
 * @author zlac358
 */
public enum Symbol {
  LEFT_BRACKET("("), RIGHT_BRACKET(")"), TIME("*"), DIVIDE("/"), PLUS("+"), MINUS("-"), INVALID(
      "Invalid");

  private String symbol;

  /**
   * Initialises the string for each enumerated value.
   * 
   * @param sym String value for each mathematical symbol.
   */
  Symbol(String sym) {
    this.symbol = sym;
  }

  /**
   * Overrides default toString method.
   *
   * @return symbol String assigned to each enumerated symbol value.
   */
  public String toString() {
    return symbol;
  }
}

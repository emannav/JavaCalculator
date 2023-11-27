package application;

import java.util.Objects;

/**
 * Entry class allows only specific data types for the Stack class.
 * 
 * @author zlac358
 */
public class Entry {

  private float number;
  private Symbol other;
  private String str;
  private Type type;

  /**
   * Constructs a numerical entry and sets data type.
   * 
   * @param value Initialises numerical entry.
   */
  public Entry(float value) {
    this.number = value;
    type = Type.NUMBER;
  }

  /**
   * Constructs a Symbol entry and sets data type.
   * 
   * @param which Initialises symbol entry.
   */
  public Entry(Symbol which) {
    this.other = which;
    type = Type.SYMBOL;
  }

  /**
   * Constructs a String entry and sets data type.
   * 
   * @param data Argument initialises String entry.
   */
  public Entry(String data) {
    this.str = data;
    type = Type.STRING;
  }

  /**
   * Getter for enumerated Type value.
   * 
   * @return type Current Entry variable data type.
   */
  public Type getType() {
    return type;
  }

  /**
   * Getter for current String value stored in Entry.
   * 
   * @return str Current value string entry.
   * @throws BadTypeException when current value is not a String.
   */
  public String getString() throws BadTypeException {
    if (type != Type.STRING) {
      throw new BadTypeException("Stored data is not a String value.");
    }
    return str;
  }

  /**
   * Getter for current Symbol value stored in Entry.
   * 
   * @return sym Current symbol value.
   * @throws BadTypeException when current value of Entry is not a symbol.
   */
  public Symbol getSymbol() throws BadTypeException {
    if (type != Type.SYMBOL) {
      throw new BadTypeException("Stored data is not a symbol value.");
    }
    return other;
  }

  /**
   * Getter for current numerical float value stored in Entry.
   * 
   * @return number Current float value.
   * @throws BadTypeException when current value of Entry is not a number.
   */
  public float getValue() throws BadTypeException {
    if (type != Type.NUMBER) {
      throw new BadTypeException("Stored data is not a number value.");
    }
    return number;
  }

  /**
   * Generates a hashCode for Entry objects.
   * 
   * @return hashCode Custom hash value according to Entry necessity.
   */
  @Override
  public int hashCode() {
    return Objects.hash(str, other, number, type);
  }

  /**
   * Uses the overridden hashCode method to check equality of two Entry objects.
   * 
   * @return Equality of calculated hashCodes.
   */
  public boolean equals(Object o) {
    return this.hashCode() == o.hashCode();
  }

}

package application;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import application.BadTypeException;
import application.Entry;
import application.Symbol;
import application.Type;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestEntry {

  Entry dataString;
  Entry dataSymbol;
  Entry dataNumber;

  @BeforeEach
  void init() {
    dataString = new Entry("hello");
    dataSymbol = new Entry(Symbol.PLUS);
    dataNumber = new Entry(97);
  }
  
  @Test
  // Test 1
  void testStringEntry() throws BadTypeException {
    assertEquals(dataString.getType(), Type.STRING, "String entry must return type STRING");
    assertEquals(dataString.getString(), "hello", "getString should return correct value.");
    assertThrows(BadTypeException.class, () -> dataString.getSymbol());
  }

  @Test
  // Test 2
  void testSymbolEntry() throws BadTypeException {
    assertEquals(dataSymbol.getType(), Type.SYMBOL, "Symbol entry must return type SYMBOL");
    assertEquals(dataSymbol.getSymbol(), Symbol.PLUS, "getSymbol should return correct enum.");
    assertThrows(BadTypeException.class, () -> dataSymbol.getValue());
  }

  @Test
  // Test 3
  void testNumberEntry() throws BadTypeException {
    assertEquals(dataNumber.getType(), Type.NUMBER, "Number entry must return type NUMBER");
    assertEquals(dataNumber.getValue(), 97, "getValue should return correct value.");
    assertThrows(BadTypeException.class, () -> dataNumber.getString());
  }

  @Test
  // Test 4
  void testEntriesEqualTrue() {
    Entry secondNumber = new Entry(97);
    Entry secondString = new Entry("hello");
    Entry secondSymbol = new Entry(Symbol.PLUS);
    assertEquals(dataNumber.equals(secondNumber), true, "Equal values should return true ");
    assertEquals(dataString.equals(secondString), true, "Equal String values should return true");
    assertEquals(dataSymbol.equals(secondSymbol), true, "Same symbol values should return true");
  }

  @Test
  // Test 5
  void testEntriesEqualFalse() {
    Entry falseNumber = new Entry(101);
    Entry falseString = new Entry("goodbye");
    Entry falseSymbol = new Entry(Symbol.MINUS);
    assertEquals(dataNumber.equals(falseNumber), false, "Equals method should return false.");
    assertEquals(dataString.equals(falseString), false, "Equals should return false.");
    assertEquals(dataSymbol.equals(falseSymbol), false, "Equals should return false.");
  }

  @Test
  // Test 6
  void testHashCode() {
    assertEquals(dataNumber.hashCode(), dataNumber.hashCode(), "The hashCodes should be the same.");
  }

}

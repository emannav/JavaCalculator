package application;


import static org.junit.jupiter.api.Assertions.assertEquals;

import application.Symbol;
import org.junit.jupiter.api.Test;

class TestSymbol {

  @Test
  // Test 1
  void testSymbolToString() {
    assertEquals(Symbol.LEFT_BRACKET.toString(), "(", "LEFT_BRACKET.toString must return (");
    assertEquals(Symbol.RIGHT_BRACKET.toString(), ")", "RIGHT_BRACKET.toString must return )");
    assertEquals(Symbol.TIME.toString(), "*", "TIME.toString must return *");
    assertEquals(Symbol.DIVIDE.toString(), "/", "DIVIDE.toString must return /");
    assertEquals(Symbol.PLUS.toString(), "+", "PLUS.toString must return a +");
    assertEquals(Symbol.MINUS.toString(), "-", "MINUS.toString must return -");
    assertEquals(Symbol.INVALID.toString(), "Invalid", "INVALID.toString must return Invalid");
  }
  
  // Test 2 - added during RevPolishCalc implementation.
  @Test
  void testSymbolGetValueTrue() {
    assertEquals(Symbol.findValue("+"), true, "Value exists in symbol.");
  }

}

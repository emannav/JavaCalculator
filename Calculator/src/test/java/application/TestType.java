package application;


import static org.junit.jupiter.api.Assertions.assertEquals;

import application.Type;
import org.junit.jupiter.api.Test;

class TestType {

  @Test
  // Test 1
  void testTypeToString() {
    assertEquals(Type.STRING.toString(), "String", "STRING.toString must return String");
    assertEquals(Type.NUMBER.toString(), "Number", "NUMBER.toString must return Number");
    assertEquals(Type.SYMBOL.toString(), "Symbol", "SYMBOL.toString must return Symbol");
    assertEquals(Type.INVALID.toString(), "Invalid", "INVALID.toString must return Invalid");
  }

}

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach; 
 
public class ContactTest { 
 
  private Contact c; 

  @BeforeEach
  void setUp() {
     c = new Contact("Ada Lovelace", "+1 617 555 0101");
  }

  @Test 
  void constructor_setsNameCorrectly() { 
    c = new Contact("Ada Lovelace", "+1 617 555 0101"); 
    assertEquals("Ada Lovelace", c.getName()); 
  } 
 
  @Test
  void constructor_setsPhoneCorrectly() { 
    c = new Contact("Ada Lovelace", "+1 617 555 0101"); 
    assertEquals("+1 617 555 0101", c.getPhone()); 
  } 
 
  @Test
  void getName_returnsExactString_notTransformed() { 
    c = new Contact("Grace Hopper", "555-0000"); 
    assertEquals("Grace Hopper", c.getName());
  } 
 
  @Test
  void toString_containsName() { 
    c = new Contact("Alan Turing", "555-0001"); 
    assertTrue(c.toString().contains("Alan Turing"));
  } 
 
  @Test
  void toString_containsPhone() {
    c = new Contact("Alan Turing", "555-0001");
    assertTrue(c.toString().contains("555-0001"));
  }

  @Test
  void toString_containsNameAndPhone() {
    c = new Contact("Ada Lovelace", "+1 617 555 0101");
    String s = c.toString();
    assertTrue(s.contains("Ada Lovelace"));
    assertTrue(s.contains("+1 617 555 0101"));
  }

  @Test
  void getPhone_returnsExactString_notTransformed() {
    c = new Contact("Grace Hopper", "555-0000");
    assertEquals("555-0000", c.getPhone());
  }

} 
package guru.springframework;

import org.junit.Assert;
import org.junit.Test;

public class GroovyHelloWorldTest {

  @Test
  public void getGreeting() {
    GroovyHelloWorld helloWorld = new GroovyHelloWorld();
    Assert.assertEquals("Hello world", helloWorld.getGreeting());
  }
}

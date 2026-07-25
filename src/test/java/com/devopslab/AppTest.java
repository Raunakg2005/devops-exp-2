package com.devopslab;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * Automated tests executed by Jenkins (via `mvn test`) on every build.
 * If any assertion fails, Surefire returns a non-zero exit code and
 * Jenkins marks the build UNSTABLE/FAILED — this is the "Configure
 * Jenkins to run automated tests" objective in action.
 */
public class AppTest {

    @Test
    public void addReturnsSum() {
        App app = new App();
        assertEquals(5, app.add(2, 3));
    }

    @Test
    public void addHandlesNegatives() {
        App app = new App();
        assertEquals(-1, app.add(2, -3));
    }

    @Test
    public void greetContainsName() {
        App app = new App();
        assertTrue(app.greet("Jenkins").contains("Jenkins"));
    }
}

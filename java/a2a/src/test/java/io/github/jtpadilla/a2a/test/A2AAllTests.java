package io.github.jtpadilla.a2a.test;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        TaskStateUtilTest.class,
        MessageVerifierTest.class,
        SendMessageRequestVerifierTest.class,
})
public class A2AAllTests {
}

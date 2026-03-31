package com.sandboni.core.engine.scenario.reflection.test;

import com.sandboni.core.engine.scenario.reflection.src.ReflectionCaller;
import org.junit.Test;

import java.lang.reflect.Method;

import static org.junit.Assert.assertTrue;

public class ReflectionPowerMockTest {

    @Test
    public void testReflectionCallUsingPowerMock() throws Exception {
        ReflectionCaller reflectionCaller = new ReflectionCaller();
        Method method = ReflectionCaller.class.getDeclaredMethod("reflectionCall");
        method.setAccessible(true);
        method.invoke(reflectionCaller);
        assertTrue("test case created for reflection test", true);
    }
}

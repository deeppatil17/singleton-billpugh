package com.example;

import org.junit.jupiter.api.Test;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

public class MySingletonTest {

    @Test
    public void testSingletonIdentity() {
        MySingleton instance1 = MySingleton.getInstance();
        MySingleton instance2 = MySingleton.getInstance();

        assertSame(instance1, instance2, "Both instances should be the same");
    }

    @Test
    public void testReflectionAttackBlocked() throws Exception {
        Constructor<MySingleton> constructor = MySingleton.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        try {
            constructor.newInstance();
            fail("Reflection should not be able to create a new instance.");
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            assertTrue(cause instanceof IllegalStateException, "Expected IllegalStateException to be thrown");
            assertEquals("Use getInstance();reflection isnot allowed", cause.getMessage());
        }
    }

    @Test
    public void testSerializationReturnsSameInstance() throws IOException, ClassNotFoundException {
        MySingleton instance1 = MySingleton.getInstance();

        // Serialize to byte array
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(instance1);

        // Deserialize
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        MySingleton instance2 = (MySingleton) ois.readObject();

        assertSame(instance1, instance2, "Deserialized instance should be same as original");
    }

    @Test
    public void testCloningNotAllowed() throws Exception {
        MySingleton instance = MySingleton.getInstance();

        assertThrows(CloneNotSupportedException.class, () -> {
            instance.clone(); // Will call protected clone method
        });
    }
}

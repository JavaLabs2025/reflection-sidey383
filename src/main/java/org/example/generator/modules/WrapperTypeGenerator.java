package org.example.generator.modules;

import org.example.generator.TypeGenerator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Random;

public class WrapperTypeGenerator implements GeneratorModule {

    private final Random random;

    public WrapperTypeGenerator(Random random) {
        this.random = random;
    }

    @Override
    public boolean isApplicable(Type type) {
        return type == Double.class || type == Float.class || type == Long.class ||
                type == Integer.class || type == Short.class || type == Character.class ||
                type == Byte.class || type == Boolean.class;
    }

    @Override
    public boolean nullable() {
        return true;
    }

    @Override
    public Object produce(Type type, TypeGenerator subProducer) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        if (!(type instanceof Class<?> clazz)) return null;

        if (clazz == Boolean.class) {
            return random.nextBoolean();
        }
        if (clazz == Character.class) {
            return (char) random.nextInt(Character.MIN_VALUE, Character.MAX_VALUE + 1);
        }
        if (clazz == Byte.class) {
            return (byte) random.nextInt(Byte.MIN_VALUE, Byte.MAX_VALUE + 1);
        }
        if (clazz == Short.class) {
            return (short) random.nextInt(Short.MIN_VALUE, Short.MAX_VALUE);
        }
        if (clazz == Integer.class) {
            return random.nextInt();
        }
        if (clazz == Long.class) {
            return random.nextLong();
        }
        if (clazz == Float.class) {
            return random.nextFloat();
        }
        if (clazz == Double.class) {
            return random.nextDouble();
        }
        if (clazz == Void.class) {
            return null;
        }
        throw new IllegalStateException("Unknown primitive clazz " + clazz);
    }

}

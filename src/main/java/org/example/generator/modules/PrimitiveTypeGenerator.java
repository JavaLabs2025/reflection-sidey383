package org.example.generator.modules;

import org.example.generator.TypeGenerator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Random;

public class PrimitiveTypeGenerator implements GeneratorModule {

    private final Random random;

    public PrimitiveTypeGenerator(Random random) {
        this.random = random;
    }

    @Override
    public boolean isApplicable(Type type) {
        if (type instanceof Class<?> clazz) {
            return clazz.isPrimitive();
        }
        return false;
    }

    @Override
    public boolean nullable() {
        return false;
    }

    @Override
    public Object produce(Type type, TypeGenerator subProducer) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        if (!(type instanceof Class<?> clazz)) return null;

        if (clazz == Boolean.TYPE) {
            return random.nextBoolean();
        }
        if (clazz == Character.TYPE) {
            return (char) random.nextInt(Character.MIN_VALUE, Character.MAX_VALUE + 1);
        }
        if (clazz == Byte.TYPE) {
            return (byte) random.nextInt(Byte.MIN_VALUE, Byte.MAX_VALUE + 1);
        }
        if (clazz == Short.TYPE) {
            return (short) random.nextInt(Short.MIN_VALUE, Short.MAX_VALUE);
        }
        if (clazz == Integer.TYPE) {
            return random.nextInt();
        }
        if (clazz == Long.TYPE) {
            return random.nextLong();
        }
        if (clazz == Float.TYPE) {
            return random.nextFloat();
        }
        if (clazz == Double.TYPE) {
            return random.nextDouble();
        }
        if (clazz == Void.TYPE) {
            return null;
        }
        throw new IllegalStateException("Unknown primitive clazz " + clazz);
    }

}

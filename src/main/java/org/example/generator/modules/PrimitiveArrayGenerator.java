package org.example.generator.modules;

import org.example.generator.TypeGenerator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Random;

public class PrimitiveArrayGenerator implements GeneratorModule {

    private final Random random;

    public PrimitiveArrayGenerator(Random random) {
        this.random = random;
    }

    @Override
    public boolean isApplicable(Type type) {
        if (type instanceof Class<?> clazz) {
            return clazz.isArray() && clazz.componentType().isPrimitive();
        }
        return false;
    }

    @Override
    public boolean nullable() {
        return true;
    }

    @Override
    public Object produce(Type type, TypeGenerator subProducer) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        if (!(type instanceof Class<?> clazz)) return null;

        var elementClazz = clazz.componentType();

        int arraySize = random.nextInt(1, 10);

        if (elementClazz == Boolean.TYPE) {
            var array = new boolean[arraySize];
            for (int i = 0; i < arraySize; i++) {
                array[i] = random.nextBoolean();
            }
            return array;
        }
        if (elementClazz == Character.TYPE) {
            var array = new char[arraySize];
            for (int i = 0; i < arraySize; i++) {
                array[i] = (char) random.nextInt(Character.MIN_VALUE, Character.MAX_VALUE + 1);
            }
            return array;
        }
        if (elementClazz == Byte.TYPE) {
            var array = new byte[arraySize];
            for (int i = 0; i < arraySize; i++) {
                array[i] = (byte) random.nextInt(Byte.MIN_VALUE, Byte.MAX_VALUE + 1);
            }
            return array;
        }
        if (elementClazz == Short.TYPE) {
            var array = new short[arraySize];
            for (int i = 0; i < arraySize; i++) {
                array[i] = (short) random.nextInt(Short.MIN_VALUE, Short.MAX_VALUE);
            }
            return array;
        }
        if (elementClazz == Integer.TYPE) {
            var array = new int[arraySize];
            for (int i = 0; i < arraySize; i++) {
                array[i] = random.nextInt();
            }
            return array;
        }
        if (elementClazz == Long.TYPE) {
            var array = new long[arraySize];
            for (int i = 0; i < arraySize; i++) {
                array[i] = random.nextLong();
            }
            return array;
        }
        if (elementClazz == Float.TYPE) {
            var array = new float[arraySize];
            for (int i = 0; i < arraySize; i++) {
                array[i] = random.nextFloat();
            }
            return array;
        }
        if (elementClazz == Double.TYPE) {
            var array = new double[arraySize];
            for (int i = 0; i < arraySize; i++) {
                array[i] = random.nextDouble();
            }
            return array;
        }
        if (elementClazz == Void.TYPE) {
            throw new IllegalArgumentException("Can't create void array");
        }
        throw new IllegalStateException("Unknown primitive clazz " + elementClazz);
    }
}

package org.example.generator.modules;

import org.example.generator.TypeGenerator;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Random;

public class ArrayGenerator implements GeneratorModule {

    private final Random random;

    public ArrayGenerator(Random random) {
        this.random = random;
    }

    @Override
    public boolean isApplicable(Type type) {
        if (type instanceof Class<?> clazz) {
            return clazz.isArray() && !clazz.getComponentType().isPrimitive();
        }
        return false;
    }

    @Override
    public boolean nullable() {
        return true;
    }

    @Override
    public Object produce(Type type, TypeGenerator subProducer) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        if (!(type instanceof Class<?> clazz)) {
            throw new IllegalArgumentException("Type " + type.getTypeName() + " is not class");
        }

        var componentClazz = clazz.componentType();

        int arraySize = random.nextInt(1, 10);
        Object[] array = (Object[]) Array.newInstance(componentClazz, arraySize);
        for (int i = 0; i < arraySize; i++) {
            array[i] = subProducer.generate(componentClazz);
        }
        return array;
    }
}

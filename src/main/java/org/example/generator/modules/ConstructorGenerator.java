package org.example.generator.modules;

import org.example.generator.TypeGenerator;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Random;

public class ConstructorGenerator implements GeneratorModule {

    private final Random random;

    public ConstructorGenerator(Random random) {
        this.random = random;
    }

    @Override
    public boolean isApplicable(Type type) {
        if (type instanceof Class<?> clazz) {
            return clazz.getConstructors().length > 0;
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

        Constructor<?>[] constructors = clazz.getDeclaredConstructors();

        if (constructors.length == 0) {
            throw new IllegalArgumentException("Can't found any constructor for " + clazz.getSimpleName());
        }

        int randomConstructorIndex = random.nextInt(constructors.length);
        var constructor = constructors[randomConstructorIndex];
        Type[] types = constructor.getGenericParameterTypes();
        if (types.length == 0) {
            return constructor.newInstance();
        }
        Object[] instances = new Object[types.length];
        for (int i = 0; i < types.length; i++) {
            instances[i] = subProducer.generate(types[i]);
        }

        return constructor.newInstance(instances);
    }
}

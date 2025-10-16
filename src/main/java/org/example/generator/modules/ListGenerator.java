package org.example.generator.modules;

import org.example.generator.TypeGenerator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class ListGenerator implements GeneratorModule {

    private final Random random = new Random();

    @Override
    public boolean isApplicable(Type type) {
        if (type instanceof ParameterizedType parameterizedType) {
            if (parameterizedType.getRawType() instanceof Class<?> clazz) {
                return clazz.isAssignableFrom(List.class);
            }
        }
        return false;
    }

    @Override
    public boolean nullable() {
        return true;
    }

    @Override
    public Object produce(Type type, TypeGenerator subProducer) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        if (type instanceof ParameterizedType parameterizedType) {
            Class<?> rawType = (Class<?>) parameterizedType.getRawType();
            if (rawType == List.class || rawType == Collection.class) {
                Type[] types = parameterizedType.getActualTypeArguments();

                int len = random.nextInt(0, 10);

                List list = new ArrayList();
                for (int i = 0; i < len; i++) {
                    list.add(subProducer.generate(types[0]));
                }
                return list;

            }
            return List.of();
        }

        throw new IllegalStateException("Wrong type " + type);
    }
}

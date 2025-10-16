package org.example.generator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;

public interface TypeGenerator {

    Object generate(Type type) throws InvocationTargetException, InstantiationException, IllegalAccessException;

}

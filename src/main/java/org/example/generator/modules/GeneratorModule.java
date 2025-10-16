package org.example.generator.modules;

import org.example.generator.TypeGenerator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;

public interface GeneratorModule {

    boolean isApplicable(Type type);

    boolean nullable();

    Object produce(Type type, TypeGenerator subProducer) throws InvocationTargetException, InstantiationException, IllegalAccessException;

}

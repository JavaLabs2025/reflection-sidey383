package org.example.generator.modules;

import org.example.generator.TypeGenerator;

import java.lang.reflect.Type;
import java.util.Objects;
import java.util.Random;

public class StringGenerator implements GeneratorModule {

    private final Random random;

    public StringGenerator(Random random) {
        this.random = random;
    }

    @Override
    public boolean isApplicable(Type type) {
        return Objects.equals(type, String.class);
    }

    @Override
    public boolean nullable() {
        return true;
    }

    @Override
    public Object produce(Type type, TypeGenerator subProducer) {
        return "asadasd" + random.nextInt();
    }
}

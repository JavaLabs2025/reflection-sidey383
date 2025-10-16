package org.example.generator;

import org.example.generator.modules.*;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class Generator {

    private static final int maxDepth = 20;
    private static final double nullChance = 0.05;

    private final Random random;
    private final Collection<GeneratorModule> generators;

    public Generator() {
        this(new Random());
    }

    public Generator(Random random) {
        this.random = random;
        generators = List.of(
                new StringGenerator(random),
                new WrapperTypeGenerator(random),
                new PrimitiveTypeGenerator(random),
                new PrimitiveArrayGenerator(random),
                new ArrayGenerator(random),
                new ListGenerator(),
                new ConstructorGenerator(random),
                new InheritorClassesGenerator(random)
        );
    }

    public Object generateValueOfType(Class<?> clazz) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        return this.generateValueOfType(clazz, 0);
    }

    private Object generateValueOfType(Type type, int depth) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        for (GeneratorModule gen : generators) {
            if (gen.isApplicable(type)) {
                if (gen.nullable() && depth != 0) {
                    if (depth >= maxDepth) {
                        return null;
                    } else if (random.nextDouble() < nullChance) {
                        return null;
                    }
                }
                return gen.produce(type, (subType) -> generateValueOfType(subType, depth+1));
            }
        }
        throw new IllegalStateException("Can't find generator for type " + type);
    }

}

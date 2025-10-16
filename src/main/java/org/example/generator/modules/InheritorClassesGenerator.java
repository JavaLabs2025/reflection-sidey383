package org.example.generator.modules;

import org.example.generator.Generetable;
import org.example.generator.PackageScanner;
import org.example.generator.TypeGenerator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.*;

public class InheritorClassesGenerator implements GeneratorModule {

    private final HashMap<Class<?>, List<Class<?>>> classCache = new HashMap<>();
    private final ConstructorGenerator constructorGenerator;
    private final Random random;

    public InheritorClassesGenerator(Random random) {
        this.random = random;
        this.constructorGenerator = new ConstructorGenerator(random);
    }

    @Override
    public boolean isApplicable(Type type) {
        if (type instanceof Class<?> clazz) {
            if (clazz.getConstructors().length > 0) return false;
            var classes = getImplementationsOf(clazz);
            return !classes.isEmpty();
        }
        return false;
    }

    @Override
    public boolean nullable() {
        return true;
    }

    @Override
    public Object produce(Type type, TypeGenerator subProducer) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        if (!(type instanceof Class<?> clazz)) throw new IllegalArgumentException("Type is not class");
        var classes = getImplementationsOf(clazz);
        if (classes.isEmpty()) throw new IllegalStateException("Can't found any implementation for " + type);
        var classToCreate = classes.get(random.nextInt(classes.size()));
        return constructorGenerator.produce(classToCreate, subProducer);
    }

    private List<Class<?>> getImplementationsOf(Class<?> clazz) {
        return classCache.computeIfAbsent(clazz, (ignore) -> new ArrayList<>(foundImplementations((clazz))));
    }

    private Set<Class<?>> foundImplementations(Class<?> clazz) {
        return PackageScanner.findClasses("org.example.classes", (testedClass) -> {
            boolean hasAnnotation = testedClass.getDeclaredAnnotation(Generetable.class) != null;
            boolean isAssignable = clazz.isAssignableFrom(testedClass);
            if (isAssignable && hasAnnotation) {
                var constructors = testedClass.getConstructors();
                return constructors.length > 0;
            }
            return false;
        });
    }
}

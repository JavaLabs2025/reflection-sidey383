package org.example.generator.modules;

import org.example.generator.Generator;
import org.example.generator.TypeGenerator;

import java.lang.reflect.*;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

@Deprecated
public class ProxyClassGenerator implements GeneratorModule {

    private final BaseInvocationHandler baseInvocationHandler = new BaseInvocationHandler();

    @Override
    public boolean isApplicable(Type type) {
        if (type instanceof Class<?> clazz) {
            return clazz.getConstructors().length == 0;
        }
        return false;
    }

    @Override
    public boolean nullable() {
        return false;
    }

    @Override
    public Object produce(Type type, TypeGenerator subProducer) throws InvocationTargetException, InstantiationException, IllegalAccessException {
        if (!(type instanceof Class<?> clazz)) throw new IllegalArgumentException("Type is not class");
        return Proxy.newProxyInstance(
                Thread.currentThread().getContextClassLoader(),
                new Class<?>[]{clazz},
                baseInvocationHandler
        );
    }

    private static class BaseInvocationHandler implements InvocationHandler {

        private final Object object = new Object();

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            if (method.getDeclaringClass() == Objects.class) {
                return method.invoke(object, args);
            }
            int hash;
            if (args != null) {
                Object[] forHash = Arrays.copyOf(args, args.length + 1);
                forHash[args.length] = proxy;
                hash = Objects.hash(forHash);
            } else {
                hash = Objects.hash(proxy);
            }
            var rand = new Random(hash);
            Generator generator = new Generator(rand);
            return generator.generateValueOfType(method.getReturnType());
        }
    }
}

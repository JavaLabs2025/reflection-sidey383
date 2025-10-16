package org.example;


import org.example.classes.*;
import org.example.generator.Generator;

import java.util.Collection;
import java.util.List;
import java.util.Random;

public class GenerateExample {
    public static void main(String[] args) {
        var gen = new Generator(new Random(42));
        Collection<Class<?>> producedClasses = List.of(
                BinaryTreeNode.class,
                Cart.class,
                Example.class,
                Product.class,
                Rectangle.class,
                Triangle.class,
                Shape.class
        );
        try {
            for (var clazz : producedClasses) {
                try {
                    for (int i = 0; i < 100; i++) {
                        Object generated = gen.generateValueOfType(clazz);
                        System.out.println("Produce " + clazz.getSimpleName() + ": " + generated);
                    }
                } catch (Throwable t) {
                    System.err.println("Fail to produce " + clazz.getSimpleName());
                    t.printStackTrace();
                }
            }
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
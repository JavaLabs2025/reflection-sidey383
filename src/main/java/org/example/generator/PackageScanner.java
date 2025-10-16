package org.example.generator;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

public class PackageScanner {

    public static Set<Class<?>> findClasses(
            String packageName,
            Predicate<Class<?>> filter
    ) {
        Set<Class<?>> result = new HashSet<>();
        try {
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            String path = packageName.replace('.', '/');
            Enumeration<URL> resources = classLoader.getResources(path);

            while (resources.hasMoreElements()) {
                var resource = resources.nextElement();
                if (resource.getProtocol().equals("file")) {
                    try {
                        Path directory = Path.of(resource.toURI());
                        result.addAll(findAnnotatedClasses(classLoader, directory, packageName, filter));
                    } catch (URISyntaxException | IOException ignore) {
                    }
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Collections.unmodifiableSet(result);
    }

    private static Set<Class<?>> findAnnotatedClasses(
            ClassLoader classLoader,
            Path directory,
            String packageName,
            Predicate<Class<?>> filter
    ) throws IOException {
        if (!Files.isDirectory(directory))
            return Set.of();
        Set<Class<?>> classes = new HashSet<>();

        Files.walkFileTree(directory,
                new ClassFileVisitor(
                        classLoader,
                        directory,
                        classes,
                        filter,
                        packageName
                )
        );
        return classes;
    }

    private record ClassFileVisitor(
            ClassLoader classLoader,
            Path basePath,
            Set<Class<?>> accumulator,
            Predicate<Class<?>> filter,
            String packageName
    ) implements FileVisitor<Path> {

        @Override
        public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
            if (!file.getFileName().toString().endsWith(".class")) {
                return FileVisitResult.CONTINUE;
            }
            String packageRelativeName = basePath.relativize(file).toString();
            packageRelativeName = packageRelativeName.substring(0, packageRelativeName.length() - 6);
            packageRelativeName = packageRelativeName.replace(File.separatorChar, '.');
            String className = packageName + "." + packageRelativeName;
            try {
                Class<?> clazz = classLoader.loadClass(className);
                if (filter.test(clazz)) {
                    accumulator.add(clazz);
                }
            } catch (ClassNotFoundException ignore) {
            }
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFileFailed(Path file, IOException exc) {
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult postVisitDirectory(Path dir, IOException exc) {
            return FileVisitResult.CONTINUE;
        }
    }

}

package academy.utils;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TextClassInspectorUtils {
    public static String inspect(Class<?> clazz) {
        StringBuilder res = new StringBuilder();
        getMyClass(clazz, res);
        getMySuperClass(clazz, res);
        getMyInterfaces(clazz, res);
        getMyFields(clazz, res);
        getMyMethods(clazz, res);
        getMyAnnotations(clazz, res);
        getHierarchy(clazz, res);
        return res.toString();
    }

    private static void getMyClass(Class<?> clazz, StringBuilder res) {
        res.append("Class: ").append(clazz.getSimpleName()).append("\n");
    }

    private static void getMySuperClass(Class<?> clazz, StringBuilder res) {
        Class<?> superclass = clazz.getSuperclass();
        res.append("Superclass: ")
                .append(superclass != null ? superclass.getSimpleName() : "None")
                .append("\n");
    }

    private static void getMyInterfaces(Class<?> clazz, StringBuilder res) {
        res.append("Interfaces:\n");
        for (Class<?> i : clazz.getInterfaces()) {
            res.append("  - ").append(i.getSimpleName()).append("\n");
        }
    }

    private static void getMyFields(Class<?> clazz, StringBuilder res) {
        res.append("Fields:\n");
        for (Field f : clazz.getDeclaredFields()) {
            res.append("  - ")
                    .append(Modifier.toString(f.getModifiers()))
                    .append(" ")
                    .append(f.getName())
                    .append(" (")
                    .append(f.getType().getSimpleName())
                    .append(")\n");
        }
    }

    private static void getMyMethods(Class<?> clazz, StringBuilder res) {
        res.append("Methods:\n");
        for (Method method : clazz.getDeclaredMethods()) {
            res.append("  - ")
                    .append(Modifier.toString(method.getModifiers()))
                    .append(" ")
                    .append(method.getName())
                    .append("(");
            Class<?>[] params = method.getParameterTypes();
            for (int i = 0; i < params.length; i++) {
                res.append(params[i].getSimpleName());
                if (i < params.length - 1) {
                    res.append(", ");
                }
            }
            res.append(") : ").append(method.getReturnType().getSimpleName()).append("\n");
        }
    }

    private static void getMyAnnotations(Class<?> clazz, StringBuilder res) {
        res.append("Annotations:\n");
        for (Annotation a : clazz.getAnnotations()) {
            res.append("  - @").append(a.annotationType().getSimpleName()).append("\n");
        }
    }

    private static void getHierarchy(Class<?> clazz, StringBuilder res) {
        res.append("Hierarchy:\n");
        buildHierarchyText(clazz, res);
    }

    private static void buildHierarchyText(Class<?> clazz, StringBuilder res) {
        List<Class<?>> chain = new ArrayList<>();
        Class<?> current = clazz;
        while (current != null && current != Object.class) {
            chain.add(current);
            current = current.getSuperclass();
        }
        Collections.reverse(chain);
        for (int i = 0; i < chain.size(); i++) {
            if (i == 0) {
                res.append(chain.get(i).getSimpleName()).append("\n");
            } else {
                res.append("  ".repeat(i))
                        .append("└── ")
                        .append(chain.get(i).getSimpleName())
                        .append("\n");
            }
        }
    }
}

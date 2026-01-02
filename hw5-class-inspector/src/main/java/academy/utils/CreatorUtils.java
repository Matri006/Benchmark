package academy.utils;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class CreatorUtils {
    private static final Random random = new Random();

    public static <T> T create(Class<T> clazz, int depth) {
        if (depth > 3) return null;
        try {
            Constructor<T> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            T instance = constructor.newInstance();
            for (Field field : clazz.getDeclaredFields()) {
                field.setAccessible(true);
                Object value = generateValue(field.getType(), depth + 1);
                field.set(instance, value);
            }
            return instance;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static Object generateValue(Class<?> type, int depth) {
        if (type.isArray()) {
            Class<?> componentType = type.getComponentType();
            int length = random.nextInt(3) + 1;
            Object array = Array.newInstance(componentType, length);

            for (int i = 0; i < length; i++) {
                Object value = generateValue(componentType, depth + 1);
                Array.set(array, i, value);
            }
            return array;
        }
        if (type == String.class) {
            return UUID.randomUUID().toString();
        }
        if (type == int.class || type == Integer.class) {
            return random.nextInt(100);
        }
        if (type == boolean.class || type == Boolean.class) {
            return random.nextBoolean();
        }
        if (type == double.class || type == Double.class) {
            return random.nextDouble();
        }
        if (List.class.isAssignableFrom(type)) {
            return new ArrayList<>();
        }
        if (!type.isPrimitive()) {
            return create(type, depth);
        }
        return null;
    }
}

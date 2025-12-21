package academy.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JsonClassInspectorUtils {
    public JsonClassInspectorUtils() {}

    public static String inspect(Class<?> clazz) throws JsonProcessingException {
        Map<String, Object> res = new LinkedHashMap<>();
        getMyClass(res, clazz);
        getMySuperClass(res, clazz);
        getMyInterfaces(res, clazz);
        getMyFields(res, clazz);
        getMyMethods(res, clazz);
        getMyAnnotations(res, clazz);
        getMyHierarchy(res, clazz);
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        return mapper.writeValueAsString(res);
    }

    private static void getMyClass(Map<String, Object> res, Class<?> clazz) {
        res.put("class", clazz.getSimpleName());
    }

    private static void getMySuperClass(Map<String, Object> res, Class<?> clazz) {
        Class<?> superclass = clazz.getSuperclass();
        res.put("superclass", superclass != null ? superclass.getSimpleName() : null);
    }

    private static void getMyInterfaces(Map<String, Object> res, Class<?> clazz) {
        List<String> interfaces = new ArrayList<>();
        for (Class<?> i : clazz.getInterfaces()) {
            interfaces.add(i.getSimpleName());
        }
        res.put("interfaces", interfaces);
    }

    private static void getMyFields(Map<String, Object> res, Class<?> clazz) {
        List<Map<String, String>> fields = new ArrayList<>();
        for (Field f : clazz.getDeclaredFields()) {
            Map<String, String> field = new LinkedHashMap<>();
            field.put("access", Modifier.toString(f.getModifiers()));
            field.put("name", f.getName());
            field.put("type", f.getType().getSimpleName());
            fields.add(field);
        }
        res.put("fields", fields);
    }

    private static void getMyMethods(Map<String, Object> res, Class<?> clazz) {
        List<Map<String, Object>> methods = new ArrayList<>();
        for (Method method : clazz.getDeclaredMethods()) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("access", Modifier.toString(method.getModifiers()));
            m.put("name", method.getName());
            List<String> params = new ArrayList<>();
            for (Class<?> p : method.getParameterTypes()) {
                params.add(p.getSimpleName());
            }
            m.put("params", params);
            m.put("returnType", method.getReturnType().getSimpleName());
            methods.add(m);
        }
        res.put("methods", methods);
    }

    private static void getMyAnnotations(Map<String, Object> res, Class<?> clazz) {
        List<String> annotations = new ArrayList<>();
        for (Annotation a : clazz.getAnnotations()) {
            annotations.add(a.annotationType().getSimpleName());
        }
        res.put("annotations", annotations);
    }

    private static void getMyHierarchy(Map<String, Object> res, Class<?> clazz) {
        res.put("hierarchy", buildHierarchyJson(clazz));
    }

    private static Map<String, Object> buildHierarchyJson(Class<?> clazz) {
        List<Class<?>> hierarchy = new ArrayList<>();
        Class<?> current = clazz;
        while (current != null && current != Object.class) {
            hierarchy.add(current);
            current = current.getSuperclass();
        }
        Collections.reverse(hierarchy);
        Map<String, Object> root = new LinkedHashMap<>();
        Map<String, Object> currentNode = root;
        for (Class<?> cls : hierarchy) {
            Map<String, Object> next = new LinkedHashMap<>();
            currentNode.put(cls.getSimpleName(), next);
            currentNode = next;
        }
        return root;
    }
}

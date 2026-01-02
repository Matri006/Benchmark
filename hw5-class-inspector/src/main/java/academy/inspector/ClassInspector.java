package academy.inspector;

import academy.utils.CreatorUtils;
import academy.utils.JsonClassInspectorUtils;
import academy.utils.TextClassInspectorUtils;
import com.fasterxml.jackson.core.JsonProcessingException;

public class ClassInspector {
    public static String inspect(Class<?> clazz, String format) throws JsonProcessingException {
        if (format.equalsIgnoreCase(Format.TEXT.name())) {
            return TextClassInspectorUtils.inspect(clazz);
        }
        if (format.equalsIgnoreCase(Format.JSON.name())) {
            return JsonClassInspectorUtils.inspect(clazz);
        }
        throw new IllegalArgumentException("Unknown format: " + format);
    }

    public static <T> T create(Class<T> clazz) {
        return CreatorUtils.create(clazz, 0);
    }
}

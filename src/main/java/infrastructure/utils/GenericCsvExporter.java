package infrastructure.utils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import domain.exceptions.BusinessException;

public class GenericCsvExporter {
    public <T> String export(List<T> data, List<String> columns) {
        if (columns == null || columns.isEmpty()) {
            throw new BusinessException("At least one column must be selected.");
        }
        StringBuilder csv = new StringBuilder();
        csv.append(String.join(",", columns)).append(System.lineSeparator());

        if (data == null || data.isEmpty()) {
            return csv.toString();
        }

        for (T item : data) {
            List<String> row = new ArrayList<>();
            for (String column : columns) {
                row.add(escape(readField(item, column.trim())));
            }
            csv.append(String.join(",", row)).append(System.lineSeparator());
        }
        return csv.toString();
    }

    public List<String> fieldNames(Class<?> type) {
        return fieldsFrom(type).stream()
                .map(Field::getName)
                .distinct()
                .collect(Collectors.toList());
    }

    private Object readField(Object item, String fieldName) {
        Field field = fieldsFrom(item.getClass()).stream()
                .filter(candidate -> candidate.getName().equals(fieldName))
                .findFirst()
                .orElseThrow(() -> new BusinessException("Field not found: " + fieldName));
        try {
            field.setAccessible(true);
            return field.get(item);
        } catch (IllegalAccessException exception) {
            throw new BusinessException("Cannot read field: " + fieldName);
        }
    }

    private List<Field> fieldsFrom(Class<?> type) {
        List<Field> fields = new ArrayList<>();
        Class<?> current = type;
        while (current != null && current != Object.class) {
            fields.addAll(Arrays.asList(current.getDeclaredFields()));
            current = current.getSuperclass();
        }
        return fields;
    }

    private String escape(Object value) {
        if (value == null) {
            return "";
        }
        String text = String.valueOf(value);
        if (text.contains(",") || text.contains("\"") || text.contains(System.lineSeparator())) {
            return "\"" + text.replace("\"", "\"\"") + "\"";
        }
        return text;
    }
}

package com.example.tradingdemo.trade;

import java.lang.reflect.Field;

public final class TestUtils {

    private TestUtils() {
    }

    public static void setField(Object target, String fieldName, Object value) {
        try {
            Class<?> type = target.getClass();
            Field field;
            while (true) {
                try {
                    field = type.getDeclaredField(fieldName);
                    break;
                } catch (NoSuchFieldException ex) {
                    type = type.getSuperclass();
                    if (type == null) {
                        throw ex;
                    }
                }
            }
            field.setAccessible(true);
            field.set(target, value);
        } catch (Exception ex) {
            throw new RuntimeException("Could not set field '%s' on %s".formatted(fieldName, target), ex);
        }
    }
}

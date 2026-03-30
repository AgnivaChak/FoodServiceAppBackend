package com.food.foodservice.util;

public final class PhoneUtils {

    private PhoneUtils() {}

    // Normalize incoming query param values: handle %2B, leading space (from unencoded +), or leave as-is
    public static String normalizeQueryParam(String phone) {
        if (phone == null) return null;
        String p = phone.trim();
        if (p.startsWith("%2B") || p.startsWith("%2b")) {
            return "+" + p.substring(3);
        }
        if (p.startsWith(" ")) {
            return "+" + p.trim();
        }
        return p;
    }

    // Normalize phone before storing: trim and convert %2B prefix to +, preserve + if present
    public static String normalizeForStorage(String phone) {
        if (phone == null) return null;
        String p = phone.trim();
        if (p.startsWith("%2B") || p.startsWith("%2b")) {
            return "+" + p.substring(3).trim();
        }
        return p;
    }
}

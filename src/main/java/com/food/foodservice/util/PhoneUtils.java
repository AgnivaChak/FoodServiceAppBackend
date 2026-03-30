package com.food.foodservice.util;

public final class PhoneUtils {

    private PhoneUtils() {}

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

    public static String normalizeForStorage(String phone) {
        if (phone == null) return null;
        String p = phone.trim();
        if (p.startsWith("%2B") || p.startsWith("%2b")) {
            return "+" + p.substring(3).trim();
        }
        return p;
    }
}

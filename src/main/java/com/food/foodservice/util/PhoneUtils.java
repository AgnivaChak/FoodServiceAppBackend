package com.food.foodservice.util;

public final class PhoneUtils {

    private PhoneUtils() {}

    public static String normalizePhone(String phone) {
        if (phone == null) return null;

        String p = phone.trim();

        
        if (p.startsWith("%2B") || p.startsWith("%2b")) {
            p = "+" + p.substring(3).trim();
        }

       
        if (!p.startsWith("+")) {
            p = "+" + p;
        }

        return p;
    }
}
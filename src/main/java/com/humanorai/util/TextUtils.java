package com.humanorai.util;

public class TextUtils {

    /**
     * Tüm özel karakterleri kaldırır
     */
    public static String removeAllSpecialChars(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("[^\\w\\s]", "");
    }

    /**
     * Kelime sayısını döndürür
     */
    public static int countWords(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        return text.trim().split("\\s+").length;
    }

    /**
     * Karakteri sayısını döndürür
     */
    public static int countCharacters(String text) {
        if (text == null) {
            return 0;
        }
        return text.length();
    }

    /**
     * İlk N karakteri döndürür
     */
    public static String getFirstNCharacters(String text, int n) {
        if (text == null || text.length() < n) {
            return text;
        }
        return text.substring(0, n);
    }

    /**
     * Metni büyük harfe çevirir
     */
    public static String toUpperCase(String text) {
        return text != null ? text.toUpperCase() : "";
    }

    /**
     * Metni küçük harfe çevirir
     */
    public static String toLowerCase(String text) {
        return text != null ? text.toLowerCase() : "";
    }
}
package com.humanorai. service;

import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;

@Service
public class DataCleaningService {

    /**
     * Metni HTML taglarından, fazla whitespace'ten ve özel karakterlerden temizler
     */
    public String cleanText(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        try {
            // Input boyut kontrolü
            if (text.length() > 100000) { // 100KB limit
                text = text.substring(0, 100000);
            }

            // HTML tag temizleme - güvenli parse
            text = Jsoup.parse(text).text();

            // Fazla whitespace temizleme
            text = text.replaceAll("\\s+", " ");

            // Başta ve sonda whitespace temizleme
            text = text.trim();

        } catch (Exception e) {
            // Parse hatası durumunda fallback
            text = text.replaceAll("<[^>]*>", ""); // Basit HTML tag temizleme
            text = text.replaceAll("\\s+", " ").trim();
        }

        return text;
    }

    /**
     * Duplicate kontrol için hash oluşturur
     */
    public String generateHash(String text) {
        if (text == null || text. isEmpty()) {
            return "";
        }
        return Integer.toHexString(text. hashCode());
    }

    /**
     * Null ve boş değerleri kontrol eder
     */
    public boolean isValid(String text) {
        return text != null && !text.trim().isEmpty();
    }

    /**
     * Özel karakterleri kaldırır
     */
    public String removeSpecialChars(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("[^\\w\\s]", "");
    }
}
package com.humanorai.service;

import org.junit.jupiter.api.BeforeEach;
import org. junit.jupiter.api.Test;

import static org.junit.jupiter.api. Assertions.*;

public class DataCleaningServiceTest {

    private DataCleaningService dataCleaningService;

    @BeforeEach
    public void setUp() {
        dataCleaningService = new DataCleaningService();
    }

    @Test
    public void testCleanText_RemoveHtmlTags() {
        String input = "This is <b>bold</b> and <i>italic</i> text";
        String expected = "This is bold and italic text";

        String result = dataCleaningService.cleanText(input);

        assertEquals(expected, result);
    }

    @Test
    public void testCleanText_RemoveExtraWhitespace() {
        String input = "This   has    extra    spaces";
        String expected = "This has extra spaces";

        String result = dataCleaningService.cleanText(input);

        assertEquals(expected, result);
    }

    @Test
    public void testCleanText_TrimWhitespace() {
        String input = "   Text with leading and trailing spaces   ";
        String expected = "Text with leading and trailing spaces";

        String result = dataCleaningService.cleanText(input);

        assertEquals(expected, result);
    }

    @Test
    public void testCleanText_Null() {
        String result = dataCleaningService.cleanText(null);

        assertEquals("", result);
    }

    @Test
    public void testCleanText_Empty() {
        String result = dataCleaningService.cleanText("");

        assertEquals("", result);
    }

    @Test
    public void testCleanText_ComplexHtml() {
        String input = "<div><p>Hello <span>World</span></p></div>";
        String expected = "Hello World";

        String result = dataCleaningService.cleanText(input);

        assertEquals(expected, result);
    }

    @Test
    public void testGenerateHash_Consistency() {
        String text = "Test text for hashing";

        String hash1 = dataCleaningService.generateHash(text);
        String hash2 = dataCleaningService.generateHash(text);

        assertEquals(hash1, hash2);
    }

    @Test
    public void testGenerateHash_Different() {
        String text1 = "Text 1";
        String text2 = "Text 2";

        String hash1 = dataCleaningService.generateHash(text1);
        String hash2 = dataCleaningService.generateHash(text2);

        assertNotEquals(hash1, hash2);
    }

    @Test
    public void testIsValid_ValidText() {
        boolean result = dataCleaningService. isValid("Valid text");

        assertTrue(result);
    }

    @Test
    public void testIsValid_EmptyText() {
        boolean result = dataCleaningService.isValid("");

        assertFalse(result);
    }

    @Test
    public void testIsValid_NullText() {
        boolean result = dataCleaningService.isValid(null);

        assertFalse(result);
    }

    @Test
    public void testRemoveSpecialChars() {
        String input = "Hello@World#123! ";
        String expected = "HelloWorld123";

        String result = dataCleaningService.removeSpecialChars(input);

        assertEquals(expected, result);
    }
}
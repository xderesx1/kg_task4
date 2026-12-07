package com.cgvsu.objreader;

import com.cgvsu.math.Vector3f;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

class ObjReaderTest {

    @Test
    public void testParseVertex01() {
        ArrayList<String> wordsInLineWithoutToken = new ArrayList<>(Arrays.asList("1.01", "1.02", "1.03"));
        Vector3f result = ObjReader.parseVertex(wordsInLineWithoutToken, 5);
        Vector3f expectedResult = new Vector3f(1.01f, 1.02f, 1.03f);
        Assertions.assertTrue(result.equals(expectedResult));
    }

    @Test
    public void testParseVertex02() {
        ArrayList<String> wordsInLineWithoutToken = new ArrayList<>(Arrays.asList("1.01", "1.02", "1.03"));
        Vector3f result = ObjReader.parseVertex(wordsInLineWithoutToken, 5);
        Vector3f expectedResult = new Vector3f(1.01f, 1.02f, 1.10f);
        Assertions.assertFalse(result.equals(expectedResult));
    }

    @Test
    public void testParseVertex03() {
        ArrayList<String> wordsInLineWithoutToken = new ArrayList<>(Arrays.asList("ab", "o", "ba"));
        ObjReaderException exception = Assertions.assertThrows(ObjReaderException.class,
                () -> ObjReader.parseVertex(wordsInLineWithoutToken, 10));
        Assertions.assertEquals("Error parsing OBJ file on line: 10. Failed to parse float value.",
                exception.getMessage());
    }

    @Test
    public void testParseVertex04() {
        ArrayList<String> wordsInLineWithoutToken = new ArrayList<>(Arrays.asList("1.0", "2.0"));
        ObjReaderException exception = Assertions.assertThrows(ObjReaderException.class,
                () -> ObjReader.parseVertex(wordsInLineWithoutToken, 10));
        Assertions.assertEquals("Error parsing OBJ file on line: 10. Too few vertex arguments.",
                exception.getMessage());
    }

    @Test
    public void testParseVertexWithFourthValueKeepsXyz() {
        ArrayList<String> wordsInLineWithoutToken = new ArrayList<>(Arrays.asList("1.0", "2.0", "3.0", "4.0"));
        Vector3f result = ObjReader.parseVertex(wordsInLineWithoutToken, 10);
        Assertions.assertTrue(result.equals(new Vector3f(1.0f, 2.0f, 3.0f)));
    }
}

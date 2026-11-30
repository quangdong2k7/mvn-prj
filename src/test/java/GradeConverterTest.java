import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class GradeConverterTest {
    private GradeConverter converter;

    @Before
    public void setUp() throws Exception {
        converter = new GradeConverter();
    }

    @Test
    public void testConvert1() {
        String expected = "A";
        String actual = converter.convert(100);
        assertEquals(expected, actual);
    }

    @Test
    public void testConvert2() {
        String expected = "A";
        String actual = converter.convert(90);
        assertEquals(expected, actual);
    }

    @Test
    public void testConvert3() {
        String expected = "B";
        String actual = converter.convert(80);
        assertEquals(expected, actual);
    }

    @Test
    public void testConvert4() {
        String expected = "C";
        String actual = converter.convert(70);
        assertEquals(expected, actual);
    }

    @Test
    public void testConvert5() {
        String expected = "E";
        String actual = converter.convert(39);
        assertEquals(expected, actual);
    }

    @Test
    public void testConvert6() {
        String expected = "E";
        String actual = converter.convert(23);
        assertEquals(expected, actual);
    }

    @Test
    public void testConvert7() {
        String expected = "Invalid";
        String actual = converter.convert(-39);
        assertEquals(expected, actual);
    }

    @Test
    public void testConvert8() {
        String expected = "Invalid";
        String actual = converter.convert(102);
        assertEquals(expected, actual);
    }

    @Test
    public void testConvert9() {
        String expected = "E";
        String actual = converter.convert(11);
        assertEquals(expected, actual);
    }


    @Test
    public void testConver10() {
        String expected = "Invalid";
        String actual = converter.convert(1111111139);
        assertEquals(expected, actual);
    }
}
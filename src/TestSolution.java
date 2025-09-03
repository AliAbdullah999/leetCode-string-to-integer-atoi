import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void testSimpleNumber() {
        assertEquals(42, solution.myAtoi("42"));
    }

    @Test
    void testNegativeNumberWithWhitespace() {
        assertEquals(-42, solution.myAtoi("   -042"));
    }

    @Test
    void testPositiveNumberWithPlusSign() {
        assertEquals(42, solution.myAtoi("+42"));
    }

    @Test
    void testNumberWithTrailingLetters() {
        assertEquals(1337, solution.myAtoi("1337c0d3"));
    }

    @Test
    void testNumberFollowedByMinus() {
        assertEquals(0, solution.myAtoi("0-1"));
    }

    @Test
    void testWordsBeforeNumber() {
        assertEquals(0, solution.myAtoi("words and 987"));
    }

    @Test
    void testEmptyString() {
        assertEquals(0, solution.myAtoi(""));
    }

    @Test
    void testOnlyWhitespace() {
        assertEquals(0, solution.myAtoi("    "));
    }

    @Test
    void testWhitespacesBetweenSignAndNum() {
        assertEquals(0, solution.myAtoi("  +  413"));
    }

    @Test
    void testMaxOverflow() {
        assertEquals(Integer.MAX_VALUE, solution.myAtoi("9223372036854775808"));
    }

    @Test
    void testMinOverflowPlusOne() {
        assertEquals(Integer.MIN_VALUE, solution.myAtoi("-2147483648"));
    }



    @Test
    void testMinOverflow() {
        assertEquals(Integer.MIN_VALUE, solution.myAtoi("-9223372036854775809"));
    }

    @Test
    void testLeadingZeros() {
        assertEquals(123, solution.myAtoi("00000000000123"));
    }

    @Test
    void testSignWithoutNumber() {
        assertEquals(0, solution.myAtoi("-"));
        assertEquals(0, solution.myAtoi("+"));
    }

    @Test
    void testDecimalInput() {
        assertEquals(3, solution.myAtoi("3.14159"));
    }
}

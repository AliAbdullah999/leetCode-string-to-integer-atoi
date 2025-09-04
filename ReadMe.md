# String to Integer (atoi)

Java implementation of the **myAtoi** function (LeetCode Problem 8: https://leetcode.com/problems/string-to-integer-atoi/).

The function converts a string to a 32-bit signed integer, handling:
- Leading/trailing whitespaces
- Optional '+' or '-' sign
- Digits until the first non-digit character
- Overflow/underflow by clamping to `Integer.MAX_VALUE` (2147483647) or `Integer.MIN_VALUE` (-2147483648)

---

## Example

```java
Solution solution = new Solution();

System.out.println(solution.myAtoi("42"));             // 42
System.out.println(solution.myAtoi("   -042"));        // -42
System.out.println(solution.myAtoi("1337c0d3"));       // 1337
System.out.println(solution.myAtoi("-91283472332"));   // -2147483648


class Solution {
    public int myAtoi(String s) {
        int num = 0;
        boolean positive = true;
        boolean signEncountered = false;
        boolean zeroEncountered = false;

        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);
            // check for non-digit:
            // non-digit char, and we already processed some chars -> don't check whether it's a sign or not
            if (!Character.isDigit(currentChar) && num != 0) {
                break;
            } else if (!Character.isDigit(currentChar) && num == 0) {
                if (zeroEncountered)
                    break;
                // Check for whitespaces
                if (Character.isWhitespace(currentChar)) {
                    if (signEncountered)
                        break;
                    continue;
                }
                // Check Sign
                if (currentChar == '-') {
                    if (signEncountered)
                        break;
                    positive = false;
                    signEncountered = true;
                    continue;
                } else if (currentChar == '+') {
                    if (signEncountered)
                        break;
                    signEncountered = true;
                    continue;
                }
                break;
            }

            // skip leading zeros
            if (currentChar == '0' && num == 0) {
                zeroEncountered = true;
                continue;
            }
            // Here the char is definitely a digit
            int digit = Character.getNumericValue(currentChar);

            if (positive) {
                if (num > Integer.MAX_VALUE / 10 ||
                        (num == Integer.MAX_VALUE / 10 && digit > 7)) {
                    return Integer.MAX_VALUE;
                }
                num = num * 10 + digit;
            } else {
                if (num < Integer.MIN_VALUE / 10 ||
                        (num == Integer.MIN_VALUE / 10 && digit > 8)) {
                    return Integer.MIN_VALUE;
                }
                num = num * 10 - digit;  // accumulate as negative
            }

        }
        return num;
    }

}
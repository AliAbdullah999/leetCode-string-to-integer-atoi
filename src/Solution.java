class Solution {
    public int myAtoi(String s) {
        int num = 0;
        boolean positive = true;
        boolean signEncountered = false;
        boolean zeroEncountered = false;
        int overflowCheck = 1;
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);
            // check for non-digit:
            // non-digit char, and we already processed some chars -> don't check whether it's a sign or not
            if (!Character.isDigit(currentChar) && !sb.isEmpty()){
                break;
            }

            else if (!Character.isDigit(currentChar) && sb.isEmpty()){
                if (zeroEncountered)
                    break;
                // Check for whitespaces
                if (Character.isWhitespace(currentChar)){
                    if (signEncountered)
                        break;
                    continue;
                }
                // Check Sign
                if (currentChar == '-'){
                    if (signEncountered)
                        break;
                    positive = false;
                    signEncountered = true;
                    continue;
                }
                else if (currentChar == '+'){
                    if (signEncountered)
                        break;
                    signEncountered = true;
                    continue;
                }
                break;
            }

            // skip leading zeros
            if (currentChar == '0' && sb.isEmpty()){
                zeroEncountered = true;
                continue;
            }
            // Here the char is definitely a digit
            sb.append(currentChar);
        }
        if (sb.isEmpty())
            return num;
        overflowCheck = outOf(sb.toString(), positive);
        if (overflowCheck > 0) return Integer.MAX_VALUE;
        else if (overflowCheck < 0) return Integer.MIN_VALUE;
        else {
            // parse sb content to int
            num = Integer.parseInt(sb.toString());
            if (!positive)
                num = - num;
        }

        return num;
    }

    private int outOf(String num, boolean positive) {
        String MAX_STR = String.valueOf(Integer.MAX_VALUE);
        String MIN_STR = String.valueOf(Integer.MIN_VALUE).substring(1);

        if (positive) {
            if (num.length() > MAX_STR.length()) {
                return 1; // overflow
            } else if (num.length() == MAX_STR.length() && num.compareTo(MAX_STR) > 0) {
                return 1; // overflow
            }
        } else {
            if (num.length() > MIN_STR.length()) {
                return -1; // underflow
            } else if (num.length() == MIN_STR.length() && num.compareTo(MIN_STR) >= 0) {
                return -1; // underflow
            }
        }
        return 0; // safe
    }

}
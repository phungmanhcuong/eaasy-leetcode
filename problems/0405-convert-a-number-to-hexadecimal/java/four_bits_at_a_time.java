class Solution {
    public String toHex(int num) {
        if (num == 0) {
            return "0";
        }
        char[] digits = "0123456789abcdef".toCharArray();
        StringBuilder sb = new StringBuilder();
        while (num != 0) {
            sb.append(digits[num & 15]); // the lowest four bits are one hexadecimal digit
            num >>>= 4; // unsigned shift: zeros come in from the left, so a negative number also reaches 0
        }
        return sb.reverse().toString();
    }
}

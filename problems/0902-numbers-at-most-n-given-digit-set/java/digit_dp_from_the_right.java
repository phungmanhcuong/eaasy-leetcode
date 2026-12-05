class Solution {
    public int atMostNGivenDigitSet(String[] digits, int n) {
        String s = Integer.toString(n);
        int len = s.length();
        int d = digits.length;
        // tight[i]: ways to choose the digits at positions i.. so that they do not exceed n's suffix s[i..]
        int[] tight = new int[len + 1];
        tight[len] = 1; // the empty suffix
        for (int i = len - 1; i >= 0; i--) {
            int free = (int) Math.pow(d, len - 1 - i);
            for (String digit : digits) {
                char c = digit.charAt(0);
                if (c < s.charAt(i)) {
                    tight[i] += free; // anything may follow
                } else if (c == s.charAt(i)) {
                    tight[i] += tight[i + 1]; // the rest must still stay within n's suffix
                }
            }
        }
        int shorter = 0;
        for (int l = 1; l < len; l++) {
            shorter += (int) Math.pow(d, l);
        }
        return shorter + tight[0];
    }
}

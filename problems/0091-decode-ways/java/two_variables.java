class Solution {
    public int numDecodings(String s) {
        int prev2 = 1; // ways to decode the first i - 2 characters (the empty prefix has one way)
        int prev1 = s.charAt(0) == '0' ? 0 : 1; // ways to decode the first i - 1 characters
        for (int i = 2; i <= s.length(); i++) {
            int cur = 0;
            if (s.charAt(i - 1) != '0') {
                cur += prev1; // the last digit alone is a letter (1..9)
            }
            int two = (s.charAt(i - 2) - '0') * 10 + (s.charAt(i - 1) - '0');
            if (two >= 10 && two <= 26) {
                cur += prev2; // the last two digits together are a letter (10..26)
            }
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}

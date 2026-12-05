class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();
        for (int len = Math.min(m, n); len >= 1; len--) {
            if (m % len != 0 || n % len != 0) {
                continue;
            }
            String candidate = str1.substring(0, len);
            if (candidate.repeat(m / len).equals(str1) && candidate.repeat(n / len).equals(str2)) {
                return candidate; // the first hit from the top is the longest
            }
        }
        return "";
    }
}

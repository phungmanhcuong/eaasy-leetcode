class Solution {
    public String longestPalindrome(String s) {
        // t = ^#a#b#a#$ : every palindrome of s becomes an odd palindrome of t; ^ and $ stop the expansion
        StringBuilder sb = new StringBuilder("^");
        for (char c : s.toCharArray()) {
            sb.append('#').append(c);
        }
        char[] t = sb.append("#$").toString().toCharArray();
        int n = t.length;
        int[] radius = new int[n]; // radius[i] = length in s of the palindrome centred at t[i]
        int center = 0;
        int right = 0; // the palindrome around `center` reaches t[right]
        int bestCenter = 0;
        for (int i = 1; i < n - 1; i++) {
            if (i < right) {
                radius[i] = Math.min(right - i, radius[2 * center - i]); // copy from the mirror position
            }
            while (t[i + radius[i] + 1] == t[i - radius[i] - 1]) {
                radius[i]++;
            }
            if (i + radius[i] > right) {
                center = i;
                right = i + radius[i];
            }
            if (radius[i] > radius[bestCenter]) {
                bestCenter = i;
            }
        }
        int start = (bestCenter - radius[bestCenter]) / 2;
        return s.substring(start, start + radius[bestCenter]);
    }
}

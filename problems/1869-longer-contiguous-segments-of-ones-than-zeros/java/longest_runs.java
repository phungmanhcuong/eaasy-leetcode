class Solution {
    public boolean checkZeroOnes(String s) {
        int[] longest = new int[2]; // longest run of 0s and of 1s
        int run = 0;
        for (int i = 0; i < s.length(); i++) {
            run = i > 0 && s.charAt(i) == s.charAt(i - 1) ? run + 1 : 1;
            int d = s.charAt(i) - '0';
            longest[d] = Math.max(longest[d], run);
        }
        return longest[1] > longest[0];
    }
}

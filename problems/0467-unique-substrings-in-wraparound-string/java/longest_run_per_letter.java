class Solution {
    public int findSubstringInWraproundString(String s) {
        int[] longest = new int[26]; // longest[c]: length of the longest valid run that ends with letter c
        int run = 0; // length of the valid run ending at the current position
        for (int i = 0; i < s.length(); i++) {
            // the run continues when this letter follows the previous one in the alphabet (z -> a included)
            if (i > 0 && (s.charAt(i) - s.charAt(i - 1) + 26) % 26 == 1) {
                run++;
            } else {
                run = 1;
            }
            int c = s.charAt(i) - 'a';
            longest[c] = Math.max(longest[c], run);
        }
        int total = 0;
        for (int len : longest) {
            total += len; // a run of length L ending with c contains L distinct valid strings ending with c
        }
        return total;
    }
}

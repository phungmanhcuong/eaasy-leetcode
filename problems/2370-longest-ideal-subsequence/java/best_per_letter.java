class Solution {
    public int longestIdealString(String s, int k) {
        int[] best = new int[26]; // longest ideal subsequence ending with each letter
        int answer = 0;
        for (char ch : s.toCharArray()) {
            int c = ch - 'a';
            int longest = 0;
            for (int d = Math.max(0, c - k); d <= Math.min(25, c + k); d++) {
                longest = Math.max(longest, best[d]); // any letter within k can come right before
            }
            best[c] = longest + 1;
            answer = Math.max(answer, best[c]);
        }
        return answer;
    }
}

class Solution {
    public int countPalindromicSubsequence(String s) {
        int count = 0;
        for (char x = 'a'; x <= 'z'; x++) {
            int first = s.indexOf(x);
            int last = s.lastIndexOf(x);
            if (first == -1 || last - first < 2) {
                continue; // no room for a middle letter
            }
            boolean[] middle = new boolean[26];
            for (int i = first + 1; i < last; i++) {
                middle[s.charAt(i) - 'a'] = true; // x, this letter, x
            }
            for (boolean m : middle) {
                if (m) {
                    count++;
                }
            }
        }
        return count;
    }
}

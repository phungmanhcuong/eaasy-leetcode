class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        Integer[] letters = new Integer[26];
        for (int i = 0; i < 26; i++) {
            letters[i] = i;
        }
        Arrays.sort(letters, (a, b) -> count[b] - count[a]); // most frequent first
        if (count[letters[0]] > (n + 1) / 2) {
            return ""; // more copies than there are non-adjacent positions
        }
        char[] res = new char[n];
        int pos = 0; // even positions first, then the odd ones
        for (int letter : letters) {
            for (int k = 0; k < count[letter]; k++) {
                res[pos] = (char) ('a' + letter);
                pos += 2;
                if (pos >= n) {
                    pos = 1;
                }
            }
        }
        return new String(res);
    }
}

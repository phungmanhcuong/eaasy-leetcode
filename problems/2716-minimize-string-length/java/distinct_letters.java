class Solution {
    public int minimizedStringLength(String s) {
        boolean[] seen = new boolean[26];
        int distinct = 0;
        for (char c : s.toCharArray()) {
            if (!seen[c - 'a']) {
                seen[c - 'a'] = true;
                distinct++;
            }
        }
        return distinct; // one copy of each letter always stays
    }
}

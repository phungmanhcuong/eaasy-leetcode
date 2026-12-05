class Solution {
    public boolean isItPossible(String word1, String word2) {
        int[] c1 = new int[26];
        int[] c2 = new int[26];
        for (char c : word1.toCharArray()) {
            c1[c - 'a']++;
        }
        for (char c : word2.toCharArray()) {
            c2[c - 'a']++;
        }
        for (int a = 0; a < 26; a++) {
            if (c1[a] == 0) {
                continue;
            }
            for (int b = 0; b < 26; b++) {
                if (c2[b] == 0) {
                    continue;
                }
                c1[a]--; // word1 gives a, takes b
                c1[b]++;
                c2[b]--; // word2 gives b, takes a
                c2[a]++;
                if (distinct(c1) == distinct(c2)) {
                    return true;
                }
                c1[a]++; // undo
                c1[b]--;
                c2[b]++;
                c2[a]--;
            }
        }
        return false;
    }

    private int distinct(int[] count) {
        int d = 0;
        for (int c : count) {
            if (c > 0) {
                d++;
            }
        }
        return d;
    }
}

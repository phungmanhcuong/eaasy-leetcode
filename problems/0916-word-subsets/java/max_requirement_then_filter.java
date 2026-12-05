class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] need = new int[26]; // for each letter, the most copies any word of words2 asks for
        for (String w : words2) {
            int[] c = count(w);
            for (int i = 0; i < 26; i++) {
                need[i] = Math.max(need[i], c[i]);
            }
        }
        List<String> res = new ArrayList<>();
        for (String w : words1) {
            int[] have = count(w);
            boolean ok = true;
            for (int i = 0; i < 26 && ok; i++) {
                ok = have[i] >= need[i];
            }
            if (ok) {
                res.add(w);
            }
        }
        return res;
    }

    private int[] count(String w) {
        int[] c = new int[26];
        for (char ch : w.toCharArray()) {
            c[ch - 'a']++;
        }
        return c;
    }
}

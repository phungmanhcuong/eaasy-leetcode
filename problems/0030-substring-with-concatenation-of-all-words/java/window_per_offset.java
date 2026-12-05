class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res = new ArrayList<>();
        int len = words[0].length();
        int count = words.length;
        int n = s.length();
        Map<String, Integer> need = new HashMap<>();
        for (String w : words) {
            need.merge(w, 1, Integer::sum);
        }
        // the text can be cut into words in `len` ways; handle each cut with its own sliding window
        for (int offset = 0; offset < len; offset++) {
            Map<String, Integer> have = new HashMap<>();
            int used = 0; // words currently in the window
            int left = offset;
            for (int right = offset; right + len <= n; right += len) {
                String w = s.substring(right, right + len);
                if (!need.containsKey(w)) {
                    have.clear(); // no window can contain this word: restart after it
                    used = 0;
                    left = right + len;
                    continue;
                }
                have.merge(w, 1, Integer::sum);
                used++;
                while (have.get(w) > need.get(w)) { // too many copies of w: drop words from the left
                    String out = s.substring(left, left + len);
                    have.merge(out, -1, Integer::sum);
                    used--;
                    left += len;
                }
                if (used == count) {
                    res.add(left);
                }
            }
        }
        return res;
    }
}

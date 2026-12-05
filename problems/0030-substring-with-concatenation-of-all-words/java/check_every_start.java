class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res = new ArrayList<>();
        int len = words[0].length();
        int total = len * words.length;
        Map<String, Integer> need = new HashMap<>();
        for (String w : words) {
            need.merge(w, 1, Integer::sum);
        }
        for (int start = 0; start + total <= s.length(); start++) {
            Map<String, Integer> have = new HashMap<>();
            int k = 0;
            while (k < words.length) {
                String w = s.substring(start + k * len, start + (k + 1) * len);
                int seen = have.merge(w, 1, Integer::sum);
                if (seen > need.getOrDefault(w, 0)) {
                    break; // unknown word, or one copy too many
                }
                k++;
            }
            if (k == words.length) {
                res.add(start);
            }
        }
        return res;
    }
}

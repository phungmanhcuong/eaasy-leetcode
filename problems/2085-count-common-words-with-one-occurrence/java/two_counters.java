class Solution {
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> a = new HashMap<>();
        Map<String, Integer> b = new HashMap<>();
        for (String w : words1) {
            a.merge(w, 1, Integer::sum);
        }
        for (String w : words2) {
            b.merge(w, 1, Integer::sum);
        }
        int count = 0;
        for (Map.Entry<String, Integer> e : a.entrySet()) {
            if (e.getValue() == 1 && b.getOrDefault(e.getKey(), 0) == 1) {
                count++;
            }
        }
        return count;
    }
}

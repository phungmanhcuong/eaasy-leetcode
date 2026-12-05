class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> count = new HashMap<>();
        for (String w : words) {
            count.merge(w, 1, Integer::sum);
        }
        List<String> distinct = new ArrayList<>(count.keySet());
        distinct.sort((a, b) -> {
            int byCount = Integer.compare(count.get(b), count.get(a)); // more frequent first
            return byCount != 0 ? byCount : a.compareTo(b); // then alphabetical
        });
        return distinct.subList(0, k);
    }
}

class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String, Integer> count = new HashMap<>();
        for (String w : (s1 + " " + s2).split(" ")) {
            count.merge(w, 1, Integer::sum);
        }
        List<String> res = new ArrayList<>();
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            if (e.getValue() == 1) {
                res.add(e.getKey()); // once in one sentence and absent from the other
            }
        }
        return res.toArray(new String[0]);
    }
}

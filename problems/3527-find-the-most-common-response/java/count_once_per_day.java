class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        Map<String, Integer> count = new HashMap<>();
        for (List<String> day : responses) {
            for (String r : new HashSet<>(day)) { // each response once per day
                count.merge(r, 1, Integer::sum);
            }
        }
        String best = null;
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            String r = e.getKey();
            int c = e.getValue();
            if (best == null || c > count.get(best) || (c == count.get(best) && r.compareTo(best) < 0)) {
                best = r;
            }
        }
        return best;
    }
}

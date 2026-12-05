class Solution {
    public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        Map<String, Long> total = new HashMap<>();
        Map<String, Integer> best = new HashMap<>(); // creator -> index of their best video
        for (int i = 0; i < creators.length; i++) {
            String c = creators[i];
            total.merge(c, (long) views[i], Long::sum);
            Integer b = best.get(c);
            if (b == null || views[i] > views[b] || (views[i] == views[b] && ids[i].compareTo(ids[b]) < 0)) {
                best.put(c, i); // more views, or as many views and a smaller id
            }
        }
        long top = Collections.max(total.values());
        List<List<String>> res = new ArrayList<>();
        for (Map.Entry<String, Long> e : total.entrySet()) {
            if (e.getValue() == top) {
                res.add(List.of(e.getKey(), ids[best.get(e.getKey())]));
            }
        }
        return res;
    }
}

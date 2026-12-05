class Solution {
    public long maxTotal(int[] value, int[] limit) {
        Map<Integer, List<Integer>> byLimit = new HashMap<>();
        for (int i = 0; i < value.length; i++) {
            byLimit.computeIfAbsent(limit[i], z -> new ArrayList<>()).add(value[i]);
        }
        long total = 0;
        for (Map.Entry<Integer, List<Integer>> e : byLimit.entrySet()) {
            List<Integer> vals = e.getValue();
            vals.sort(Collections.reverseOrder());
            for (int t = 0; t < Math.min(e.getKey(), vals.size()); t++) {
                total += vals.get(t); // the L largest of this group
            }
        }
        return total;
    }
}

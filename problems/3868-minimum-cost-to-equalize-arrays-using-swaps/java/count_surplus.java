class Solution {
    public int minCost(int[] nums1, int[] nums2) {
        Map<Integer, Integer> inFirst = new HashMap<>();
        Map<Integer, Integer> total = new HashMap<>();
        for (int x : nums1) {
            inFirst.merge(x, 1, Integer::sum);
            total.merge(x, 1, Integer::sum);
        }
        for (int x : nums2) {
            total.merge(x, 1, Integer::sum);
        }
        int surplus = 0;
        for (Map.Entry<Integer, Integer> e : total.entrySet()) {
            if (e.getValue() % 2 == 1) {
                return -1; // cannot split evenly
            }
            surplus += Math.max(0, inFirst.getOrDefault(e.getKey(), 0) - e.getValue() / 2); // nums1 has too many
        }
        return surplus;
    }
}

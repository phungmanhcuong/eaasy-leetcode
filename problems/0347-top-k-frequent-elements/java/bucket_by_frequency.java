class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        // bucket[f]: the values that occur exactly f times; a frequency is at most n
        List<Integer>[] bucket = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int f = e.getValue();
            if (bucket[f] == null) {
                bucket[f] = new ArrayList<>();
            }
            bucket[f].add(e.getKey());
        }
        int[] res = new int[k];
        int filled = 0;
        for (int f = nums.length; f >= 1 && filled < k; f--) { // from the highest frequency down
            if (bucket[f] != null) {
                for (int value : bucket[f]) {
                    if (filled < k) {
                        res[filled++] = value;
                    }
                }
            }
        }
        return res;
    }
}

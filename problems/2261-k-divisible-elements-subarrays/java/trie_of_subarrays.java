class Solution {
    public int countDistinct(int[] nums, int k, int p) {
        List<Map<Integer, Integer>> trie = new ArrayList<>(); // node -> (number -> child node)
        trie.add(new HashMap<>());
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int node = 0;
            int divisible = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] % p == 0 && ++divisible > k) {
                    break; // too many divisible numbers from here on
                }
                Integer next = trie.get(node).get(nums[j]);
                if (next == null) { // this subarray was never seen before
                    trie.add(new HashMap<>());
                    next = trie.size() - 1;
                    trie.get(node).put(nums[j], next);
                    count++;
                }
                node = next;
            }
        }
        return count;
    }
}

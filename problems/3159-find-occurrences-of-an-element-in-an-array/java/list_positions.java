class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        List<Integer> pos = new ArrayList<>(); // where x appears, in order
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == x) {
                pos.add(i);
            }
        }
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            res[i] = queries[i] <= pos.size() ? pos.get(queries[i] - 1) : -1; // the q-th copy (1-based)
        }
        return res;
    }
}

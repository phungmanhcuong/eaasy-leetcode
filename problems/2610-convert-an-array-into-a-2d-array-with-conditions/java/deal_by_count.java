class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        int[] seen = new int[nums.length + 1]; // copies of each value placed so far
        List<List<Integer>> rows = new ArrayList<>();
        for (int x : nums) {
            int row = seen[x]++; // the i-th copy goes into row i
            if (row == rows.size()) {
                rows.add(new ArrayList<>());
            }
            rows.get(row).add(x);
        }
        return rows;
    }
}

class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        TreeSet<Integer> values = new TreeSet<>(Collections.reverseOrder()); // different values, largest first
        for (int x : nums) {
            values.add(x);
        }
        int size = Math.min(k, values.size());
        int[] res = new int[size];
        int i = 0;
        for (int v : values) {
            if (i == size) {
                break;
            }
            res[i++] = v;
        }
        return res;
    }
}

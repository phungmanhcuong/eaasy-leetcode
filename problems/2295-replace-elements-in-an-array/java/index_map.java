class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] a = nums.clone();
        Map<Integer, Integer> where = new HashMap<>(); // value -> its index (values stay distinct)
        for (int i = 0; i < a.length; i++) {
            where.put(a[i], i);
        }
        for (int[] op : operations) {
            int i = where.remove(op[0]);
            a[i] = op[1];
            where.put(op[1], i);
        }
        return a;
    }
}

class Solution {
    public int[] singleNumber(int[] nums) {
        Set<Integer> odd = new HashSet<>(); // values seen an odd number of times so far
        for (int x : nums) {
            if (!odd.add(x)) {
                odd.remove(x);
            }
        }
        int[] res = new int[2];
        int i = 0;
        for (int x : odd) {
            res[i++] = x;
        }
        return res;
    }
}

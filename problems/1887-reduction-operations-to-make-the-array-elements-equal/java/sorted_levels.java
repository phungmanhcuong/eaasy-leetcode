class Solution {
    public int reductionOperations(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int ops = 0;
        int level = 0; // distinct values below the current one
        for (int i = 1; i < a.length; i++) {
            if (a[i] != a[i - 1]) {
                level++;
            }
            ops += level; // this number steps down once per smaller distinct value
        }
        return ops;
    }
}

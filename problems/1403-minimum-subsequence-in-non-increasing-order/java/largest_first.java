class Solution {
    public List<Integer> minSubsequence(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int rest = 0;
        for (int x : a) {
            rest += x;
        }
        List<Integer> res = new ArrayList<>();
        int taken = 0;
        for (int i = a.length - 1; i >= 0 && taken <= rest; i--) { // largest first
            taken += a[i];
            rest -= a[i];
            res.add(a[i]);
        }
        return res;
    }
}

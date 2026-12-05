class Solution {
    public int[] numberGame(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        for (int i = 0; i + 1 < a.length; i += 2) {
            int t = a[i]; // Bob's (bigger) number goes in first
            a[i] = a[i + 1];
            a[i + 1] = t;
        }
        return a;
    }
}

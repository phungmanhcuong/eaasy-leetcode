class Solution {
    public int maximizeGreatness(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int beaten = 0; // how many of the smallest numbers already got a bigger partner
        for (int x : a) {
            if (x > a[beaten]) {
                beaten++; // x is placed where the next unmatched smaller number was
            }
        }
        return beaten;
    }
}

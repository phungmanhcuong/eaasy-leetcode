class Solution {
    public long largestPerimeter(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        long best = -1;
        long sum = 0; // sum of the sides before a[i]
        for (int i = 0; i < a.length; i++) {
            if (i >= 2 && a[i] < sum) { // the longest side is shorter than the others together
                best = sum + a[i];
            }
            sum += a[i];
        }
        return best;
    }
}

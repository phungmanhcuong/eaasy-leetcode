class Solution {
    public int maxScore(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        long sum = 0;
        int score = 0;
        for (int i = a.length - 1; i >= 0; i--) { // largest first
            sum += a[i];
            if (sum <= 0) {
                break; // sums only shrink from here
            }
            score++;
        }
        return score;
    }
}

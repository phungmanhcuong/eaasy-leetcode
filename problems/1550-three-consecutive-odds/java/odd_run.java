class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        int run = 0;
        for (int x : arr) {
            run = x % 2 == 1 ? run + 1 : 0; // odd numbers in a row so far
            if (run == 3) {
                return true;
            }
        }
        return false;
    }
}

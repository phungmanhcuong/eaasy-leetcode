class Solution {
    public int sumOfUnique(int[] nums) {
        int[] count = new int[101];
        for (int x : nums) {
            count[x]++;
        }
        int sum = 0;
        for (int v = 1; v <= 100; v++) {
            if (count[v] == 1) {
                sum += v;
            }
        }
        return sum;
    }
}

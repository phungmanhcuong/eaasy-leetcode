class Solution {
    public int smallestAbsent(int[] nums) {
        Set<Integer> present = new HashSet<>();
        long sum = 0;
        for (int x : nums) {
            present.add(x);
            sum += x;
        }
        int n = nums.length;
        int x = 1;
        while ((long) x * n <= sum) {
            x++; // x must be strictly above the average
        }
        while (present.contains(x)) {
            x++;
        }
        return x;
    }
}

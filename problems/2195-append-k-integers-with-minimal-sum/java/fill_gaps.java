class Solution {
    public long minimalKSum(int[] nums, int k) {
        int[] a = Arrays.stream(nums).distinct().sorted().toArray();
        long sum = 0;
        long next = 1; // the smallest number not considered yet
        for (int x : a) {
            if (k == 0) {
                break;
            }
            long take = Math.min(k, x - next); // free numbers next .. x - 1
            if (take > 0) {
                sum += (next + next + take - 1) * take / 2; // sum of a run of consecutive numbers
                k -= take;
            }
            next = x + 1L;
        }
        sum += (next + next + k - 1) * k / 2; // whatever is still needed comes after the largest number
        return sum;
    }
}

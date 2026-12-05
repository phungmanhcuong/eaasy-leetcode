class Solution {
    public int arrayPairSum(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int sum = 0;
        for (int i = 0; i < a.length; i += 2) {
            sum += a[i]; // the smaller element of the pair (a[i], a[i + 1])
        }
        return sum;
    }
}

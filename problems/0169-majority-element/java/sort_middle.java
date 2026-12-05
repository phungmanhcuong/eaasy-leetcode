class Solution {
    public int majorityElement(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        return a[a.length / 2]; // a value that fills more than half of the array must cover the middle
    }
}

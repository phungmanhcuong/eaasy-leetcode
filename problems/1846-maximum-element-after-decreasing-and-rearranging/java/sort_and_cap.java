class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int prev = 0;
        for (int x : a) {
            prev = Math.min(x, prev + 1); // can only go down, and must stay within 1 of the previous
        }
        return prev;
    }
}

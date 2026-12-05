class Solution {
    public int[] replaceElements(int[] arr) {
        int[] res = new int[arr.length];
        int maxRight = -1; // largest value to the right; -1 for the last position
        for (int i = arr.length - 1; i >= 0; i--) {
            res[i] = maxRight;
            maxRight = Math.max(maxRight, arr[i]);
        }
        return res;
    }
}

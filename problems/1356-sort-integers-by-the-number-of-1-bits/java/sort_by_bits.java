class Solution {
    public int[] sortByBits(int[] arr) {
        Integer[] boxed = new Integer[arr.length];
        for (int i = 0; i < arr.length; i++) {
            boxed[i] = arr[i];
        }
        Arrays.sort(boxed, (a, b) -> {
            int ba = Integer.bitCount(a);
            int bb = Integer.bitCount(b);
            return ba != bb ? ba - bb : a - b; // fewer 1 bits first, then smaller value
        });
        int[] res = new int[arr.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = boxed[i];
        }
        return res;
    }
}

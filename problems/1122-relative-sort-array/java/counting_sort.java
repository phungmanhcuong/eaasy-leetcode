class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];
        for (int x : arr1) {
            count[x]++;
        }
        int[] res = new int[arr1.length];
        int idx = 0;
        for (int x : arr2) { // first the values of arr2, in its order
            while (count[x] > 0) {
                res[idx++] = x;
                count[x]--;
            }
        }
        for (int x = 0; x <= 1000; x++) { // then whatever is left, ascending
            while (count[x] > 0) {
                res[idx++] = x;
                count[x]--;
            }
        }
        return res;
    }
}

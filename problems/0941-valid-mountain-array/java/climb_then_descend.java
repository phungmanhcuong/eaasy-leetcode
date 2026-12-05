class Solution {
    public boolean validMountainArray(int[] arr) {
        int n = arr.length;
        int i = 0;
        while (i + 1 < n && arr[i] < arr[i + 1]) {
            i++; // climb
        }
        if (i == 0 || i == n - 1) {
            return false; // the peak may not be the first or the last element
        }
        while (i + 1 < n && arr[i] > arr[i + 1]) {
            i++; // descend
        }
        return i == n - 1;
    }
}

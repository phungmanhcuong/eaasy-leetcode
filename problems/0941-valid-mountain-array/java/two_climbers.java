class Solution {
    public boolean validMountainArray(int[] arr) {
        int n = arr.length;
        int left = 0;
        int right = n - 1;
        while (left + 1 < n && arr[left] < arr[left + 1]) {
            left++; // climbs from the left
        }
        while (right > 0 && arr[right - 1] > arr[right]) {
            right--; // climbs from the right
        }
        return left == right && left > 0 && right < n - 1;
    }
}

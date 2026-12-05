class Solution {
    public void duplicateZeros(int[] arr) {
        int n = arr.length;
        int[] buffer = new int[n];
        int write = 0;
        for (int read = 0; read < n && write < n; read++) {
            buffer[write++] = arr[read];
            if (arr[read] == 0 && write < n) {
                buffer[write++] = 0;
            }
        }
        System.arraycopy(buffer, 0, arr, 0, n);
    }
}

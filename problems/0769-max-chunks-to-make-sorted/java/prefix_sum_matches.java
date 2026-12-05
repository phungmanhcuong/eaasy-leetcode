class Solution {
    public int maxChunksToSorted(int[] arr) {
        int chunks = 0;
        int sum = 0;
        int expected = 0; // 0 + 1 + ... + i
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            expected += i;
            if (sum == expected) {
                chunks++;
            }
        }
        return chunks;
    }
}

class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        final int none = Integer.MAX_VALUE / 2;
        int[] bestUpTo = new int[n]; // shortest good subarray that ends at index i or earlier
        int left = 0;
        int sum = 0;
        int answer = none;
        for (int right = 0; right < n; right++) {
            sum += arr[right];
            while (sum > target) { // all numbers are positive, so shrinking always lowers the sum
                sum -= arr[left++];
            }
            int shortest = right > 0 ? bestUpTo[right - 1] : none;
            if (sum == target) {
                int len = right - left + 1;
                if (left > 0) {
                    answer = Math.min(answer, len + bestUpTo[left - 1]); // pair with one ending before `left`
                }
                shortest = Math.min(shortest, len);
            }
            bestUpTo[right] = shortest;
        }
        return answer >= none ? -1 : answer;
    }
}

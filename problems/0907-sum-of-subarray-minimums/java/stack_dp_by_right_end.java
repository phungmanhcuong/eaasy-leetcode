class Solution {
    public int sumSubarrayMins(int[] arr) {
        final long mod = 1_000_000_007;
        int n = arr.length;
        long[] ending = new long[n]; // sum of the minimums of all subarrays that end at i
        Deque<Integer> stack = new ArrayDeque<>(); // indices with strictly increasing values
        long total = 0;
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            int prev = stack.isEmpty() ? -1 : stack.peek(); // the previous strictly smaller element
            // starts in (prev, i]: the minimum is arr[i]; starts <= prev: the same minimums as for end = prev
            ending[i] = ((long) arr[i] * (i - prev) + (prev >= 0 ? ending[prev] : 0)) % mod;
            total = (total + ending[i]) % mod;
            stack.push(i);
        }
        return (int) total;
    }
}

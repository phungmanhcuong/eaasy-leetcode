class Solution {
    public int sumSubarrayMins(int[] arr) {
        final long mod = 1_000_000_007;
        int n = arr.length;
        int[] left = new int[n]; // index of the previous strictly smaller element, or -1
        int[] right = new int[n]; // index of the next smaller-or-equal element, or n
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                right[stack.pop()] = i; // arr[i] is the first element to the right that is not larger
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            right[stack.pop()] = n;
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            // subarrays with arr[i] as their (leftmost) minimum: start in (left, i], end in [i, right)
            total = (total + (long) arr[i] * (i - left[i]) % mod * (right[i] - i)) % mod;
        }
        return (int) total;
    }
}

class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n = arr.length;
        // entries {i, j} for the fraction arr[i] / arr[j]; compare by cross-multiplication
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                (a, b) -> Integer.compare(arr[a[0]] * arr[b[1]], arr[b[0]] * arr[a[1]]));
        for (int i = 0; i + 1 < n; i++) {
            heap.add(new int[] {i, n - 1}); // the smallest fraction with numerator arr[i]
        }
        for (int popped = 1; popped < k; popped++) {
            int[] top = heap.poll();
            if (top[1] - 1 > top[0]) {
                heap.add(new int[] {top[0], top[1] - 1}); // same numerator, next smaller denominator
            }
        }
        int[] top = heap.peek();
        return new int[] {arr[top[0]], arr[top[1]]};
    }
}

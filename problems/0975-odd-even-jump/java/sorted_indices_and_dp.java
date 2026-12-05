class Solution {
    public int oddEvenJumps(int[] arr) {
        int n = arr.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        // odd jump: the smallest value >= arr[i] to the right, leftmost on ties
        Arrays.sort(order, (a, b) -> arr[a] != arr[b] ? Integer.compare(arr[a], arr[b]) : Integer.compare(a, b));
        int[] higher = nextToTheRight(order);
        // even jump: the largest value <= arr[i] to the right, leftmost on ties
        Arrays.sort(order, (a, b) -> arr[a] != arr[b] ? Integer.compare(arr[b], arr[a]) : Integer.compare(a, b));
        int[] lower = nextToTheRight(order);

        boolean[] odd = new boolean[n]; // can the end be reached from i if the next jump is odd-numbered
        boolean[] even = new boolean[n];
        odd[n - 1] = true;
        even[n - 1] = true;
        int good = 1;
        for (int i = n - 2; i >= 0; i--) {
            odd[i] = higher[i] >= 0 && even[higher[i]];
            even[i] = lower[i] >= 0 && odd[lower[i]];
            if (odd[i]) {
                good++; // a start makes its first jump as jump number 1
            }
        }
        return good;
    }

    /** For indices listed in the order of preference: the first later-listed index that lies to the right. */
    private int[] nextToTheRight(Integer[] order) {
        int[] res = new int[order.length];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>(); // indices still waiting, decreasing from bottom to top
        for (int i : order) {
            while (!stack.isEmpty() && stack.peek() < i) {
                res[stack.pop()] = i; // i is the next index in sorted order that is to the right
            }
            stack.push(i);
        }
        return res;
    }
}

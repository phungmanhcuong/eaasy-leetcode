class Solution {
    private final PriorityQueue<Integer> small = new PriorityQueue<>(Collections.reverseOrder()); // lower half, max on top
    private final PriorityQueue<Integer> large = new PriorityQueue<>(); // upper half, min on top
    private final Map<Integer, Integer> delayed = new HashMap<>(); // value -> copies still to be removed
    private int smallSize = 0; // elements of each heap that are really in the window
    private int largeSize = 0;

    public double[] medianSlidingWindow(int[] nums, int k) {
        double[] res = new double[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            insert(nums[i]);
            if (i >= k) {
                erase(nums[i - k]);
            }
            if (i >= k - 1) {
                res[i - k + 1] = k % 2 == 1 ? small.peek() : ((double) small.peek() + large.peek()) / 2;
            }
        }
        return res;
    }

    private void insert(int x) {
        if (small.isEmpty() || x <= small.peek()) {
            small.add(x);
            smallSize++;
        } else {
            large.add(x);
            largeSize++;
        }
        balance();
    }

    private void erase(int x) {
        delayed.merge(x, 1, Integer::sum); // do not search the heap: remember the removal
        if (x <= small.peek()) {
            smallSize--;
            if (x == small.peek()) {
                prune(small);
            }
        } else {
            largeSize--;
            if (x == large.peek()) {
                prune(large);
            }
        }
        balance();
    }

    /** Removes outdated elements from the top, so that the top is always a real element of the window. */
    private void prune(PriorityQueue<Integer> heap) {
        while (!heap.isEmpty()) {
            int top = heap.peek();
            Integer pending = delayed.get(top);
            if (pending == null) {
                break;
            }
            if (pending == 1) {
                delayed.remove(top);
            } else {
                delayed.put(top, pending - 1);
            }
            heap.poll();
        }
    }

    /** Keeps smallSize == largeSize or smallSize == largeSize + 1. */
    private void balance() {
        if (smallSize > largeSize + 1) {
            large.add(small.poll());
            smallSize--;
            largeSize++;
            prune(small);
        } else if (smallSize < largeSize) {
            small.add(large.poll());
            smallSize++;
            largeSize--;
            prune(large);
        }
    }
}

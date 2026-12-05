class Solution {
    public int primeSubarray(int[] nums, int k) {
        int limit = 50_001;
        boolean[] composite = new boolean[limit];
        composite[0] = true;
        composite[1] = true;
        for (int i = 2; (long) i * i < limit; i++) {
            if (!composite[i]) {
                for (int j = i * i; j < limit; j += i) {
                    composite[j] = true;
                }
            }
        }
        Deque<Integer> maxQ = new ArrayDeque<>(); // prime positions, values going down
        Deque<Integer> minQ = new ArrayDeque<>(); // prime positions, values going up
        int left = 0; // leftmost allowed start
        int last = -1; // the latest prime position
        int secondLast = -1; // the one before it
        long count = 0;
        for (int r = 0; r < nums.length; r++) {
            if (!composite[nums[r]]) {
                secondLast = last;
                last = r;
                while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[r]) {
                    maxQ.pollLast();
                }
                maxQ.addLast(r);
                while (!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[r]) {
                    minQ.pollLast();
                }
                minQ.addLast(r);
                while (nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > k) { // primes too far apart
                    int drop = Math.min(maxQ.peekFirst(), minQ.peekFirst()); // the older extreme leaves
                    left = drop + 1;
                    if (maxQ.peekFirst() == drop) {
                        maxQ.pollFirst();
                    }
                    if (minQ.peekFirst() == drop) {
                        minQ.pollFirst();
                    }
                }
            }
            if (secondLast >= left) { // start in left .. secondLast keeps two primes
                count += secondLast - left + 1;
            }
        }
        return (int) count;
    }
}

class Solution {
    public boolean isPossible(int[] nums) {
        // for each value v: the lengths of the subsequences that currently end at v, shortest on top
        Map<Integer, PriorityQueue<Integer>> endingAt = new HashMap<>();
        for (int x : nums) {
            PriorityQueue<Integer> before = endingAt.get(x - 1);
            int length = 1;
            if (before != null && !before.isEmpty()) {
                length = before.poll() + 1; // extend the shortest one: it needs the help most
            }
            endingAt.computeIfAbsent(x, key -> new PriorityQueue<>()).add(length);
        }
        for (PriorityQueue<Integer> lengths : endingAt.values()) {
            if (!lengths.isEmpty() && lengths.peek() < 3) {
                return false;
            }
        }
        return true;
    }
}

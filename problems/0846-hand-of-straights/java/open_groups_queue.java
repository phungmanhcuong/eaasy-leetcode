class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        TreeMap<Integer, Integer> count = new TreeMap<>();
        for (int card : hand) {
            count.merge(card, 1, Integer::sum);
        }
        Deque<Integer> started = new ArrayDeque<>(); // groups started at each of the last groupSize - 1 values
        int open = 0; // groups that still need the current value
        int prev = Integer.MIN_VALUE;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int value = e.getKey();
            int copies = e.getValue();
            if (open > 0 && value != prev + 1) {
                return false; // open groups need the next consecutive value
            }
            if (open > copies) {
                return false; // more groups waiting than cards available
            }
            started.add(copies - open); // the surplus cards start new groups
            open = copies;
            if (started.size() == groupSize) {
                open -= started.poll(); // the groups started groupSize - 1 values ago are complete
            }
            prev = value;
        }
        return open == 0;
    }
}

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }
        TreeMap<Integer, Integer> count = new TreeMap<>(); // value -> copies left, smallest value first
        for (int card : hand) {
            count.merge(card, 1, Integer::sum);
        }
        while (!count.isEmpty()) {
            int start = count.firstKey(); // the smallest card must begin a group
            int copies = count.get(start); // ... and so must every copy of it
            for (int v = start; v < start + groupSize; v++) {
                int have = count.getOrDefault(v, 0);
                if (have < copies) {
                    return false; // not enough cards to continue these groups
                }
                if (have == copies) {
                    count.remove(v);
                } else {
                    count.put(v, have - copies);
                }
            }
        }
        return true;
    }
}

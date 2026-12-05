class Solution {
    public int deleteAndEarn(int[] nums) {
        TreeMap<Integer, Integer> points = new TreeMap<>(); // value -> total of its copies, in increasing order
        for (int x : nums) {
            points.merge(x, x, Integer::sum);
        }
        int prevValue = Integer.MIN_VALUE;
        int withPrev = 0; // best total over the values so far
        int withoutPrev = 0; // best total over the values before the previous one
        for (Map.Entry<Integer, Integer> e : points.entrySet()) {
            int cur;
            if (e.getKey() == prevValue + 1) {
                cur = Math.max(withPrev, withoutPrev + e.getValue()); // neighbours: take this one or keep the previous
            } else {
                cur = withPrev + e.getValue(); // no conflict: simply add
            }
            withoutPrev = withPrev;
            withPrev = cur;
            prevValue = e.getKey();
        }
        return withPrev;
    }
}

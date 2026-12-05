class Solution {
    public boolean canCross(int[] stones) {
        Map<Integer, Set<Integer>> jumps = new HashMap<>(); // stone position -> jump lengths that can land on it
        for (int s : stones) {
            jumps.put(s, new HashSet<>());
        }
        jumps.get(0).add(0); // standing on the first stone "after a jump of 0": the next jump can only be 1
        for (int s : stones) {
            for (int k : jumps.get(s)) {
                for (int next = k - 1; next <= k + 1; next++) {
                    if (next > 0) {
                        Set<Integer> target = jumps.get(s + next);
                        if (target != null) {
                            target.add(next);
                        }
                    }
                }
            }
        }
        return !jumps.get(stones[stones.length - 1]).isEmpty();
    }
}

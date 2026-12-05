class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // ways.get(s): every combination with sum s that uses only the candidates handled so far
        List<List<List<Integer>>> ways = new ArrayList<>();
        for (int s = 0; s <= target; s++) {
            ways.add(new ArrayList<>());
        }
        ways.get(0).add(new ArrayList<>()); // one way to reach 0: take nothing
        for (int c : candidates) { // candidate in the outer loop: each combination is built in one order only
            for (int s = c; s <= target; s++) {
                for (List<Integer> prev : ways.get(s - c)) {
                    List<Integer> next = new ArrayList<>(prev);
                    next.add(c);
                    ways.get(s).add(next);
                }
            }
        }
        return ways.get(target);
    }
}

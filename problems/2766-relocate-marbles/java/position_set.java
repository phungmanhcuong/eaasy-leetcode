class Solution {
    public List<Integer> relocateMarbles(int[] nums, int[] moveFrom, int[] moveTo) {
        Set<Integer> occupied = new HashSet<>();
        for (int x : nums) {
            occupied.add(x);
        }
        for (int i = 0; i < moveFrom.length; i++) {
            occupied.remove(moveFrom[i]); // all marbles there move together
            occupied.add(moveTo[i]);
        }
        List<Integer> res = new ArrayList<>(occupied);
        Collections.sort(res);
        return res;
    }
}

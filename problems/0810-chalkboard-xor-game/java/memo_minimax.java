class Solution {
    private int[] nums;
    private Map<Integer, Boolean> memo = new HashMap<>();

    public boolean xorGame(int[] nums) {
        this.nums = nums;
        return wins((1 << nums.length) - 1);
    }

    /** Does the player to move win with the numbers in mask still on the board? */
    private boolean wins(int mask) {
        int xor = 0;
        for (int i = 0; i < nums.length; i++) {
            if ((mask >> i & 1) == 1) {
                xor ^= nums[i];
            }
        }
        if (xor == 0) {
            return true; // the XOR is 0 at the start of the turn (also when the board is empty)
        }
        Boolean known = memo.get(mask);
        if (known != null) {
            return known;
        }
        boolean res = false;
        for (int i = 0; i < nums.length && !res; i++) {
            // erasing nums[i] must not make the XOR 0 (that loses at once), and must leave the opponent losing
            if ((mask >> i & 1) == 1 && (xor ^ nums[i]) != 0 && !wins(mask & ~(1 << i))) {
                res = true;
            }
        }
        memo.put(mask, res);
        return res;
    }
}

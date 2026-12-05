class Solution {
    public long maxTotal(int[] nums, String s) {
        final long none = Long.MIN_VALUE / 4;
        long open = s.charAt(0) == '1' ? none : 0; // best total so far, index i not covered by its own token
        long held = s.charAt(0) == '1' ? nums[0] : none; // best total so far, index i covered by its own token
        for (int i = 1; i < nums.length; i++) {
            if (s.charAt(i) == '1') {
                long stay = Math.max(open, held) + nums[i];
                long step = Math.max(open + nums[i - 1], held); // covers i - 1 unless it is covered already
                held = stay;
                open = step;
            } else {
                open = Math.max(open, held);
                held = none;
            }
        }
        return Math.max(open, held);
    }
}

class Solution {
    public int numSteps(String s) {
        int steps = 0;
        int carry = 0; // 1 if an earlier "add 1" spilled into this position
        for (int i = s.length() - 1; i > 0; i--) { // the leading 1 never needs its own step
            int bit = (s.charAt(i) - '0') + carry;
            if (bit == 1) {
                steps += 2; // odd: add 1 (becomes even, carry 1), then halve
                carry = 1;
            } else {
                steps += 1; // even (bit 0, or 1 + carry = 2): just halve
            }
        }
        return steps + carry; // a final carry turns the leading 1 into 10: one more halving
    }
}

class Solution:
    def numSteps(self, s: str) -> int:
        steps = carry = 0  # carry: an earlier "add 1" spilled into this position
        for ch in reversed(s[1:]):  # the leading 1 never needs its own step
            bit = int(ch) + carry
            if bit == 1:
                steps += 2  # odd: add 1 (becomes even, carry 1), then halve
                carry = 1
            else:
                steps += 1  # even (bit 0, or 1 + carry = 2): just halve
        return steps + carry  # a final carry turns the leading 1 into 10: one more halving

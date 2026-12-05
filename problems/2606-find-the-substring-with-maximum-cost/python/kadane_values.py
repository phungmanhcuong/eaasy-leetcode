class Solution:
    def maximumCostSubstring(self, s: str, chars: str, vals: List[int]) -> int:
        value = {chr(97 + i): i + 1 for i in range(26)}  # by default, the letter's place in the alphabet
        value.update(zip(chars, vals))
        best = cur = 0  # best starts at 0: the empty substring
        for c in s:
            cur = max(0, cur) + value[c]  # extend, or start fresh
            best = max(best, cur)
        return best

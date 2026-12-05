class Solution:
    def buddyStrings(self, s: str, goal: str) -> bool:
        if len(s) != len(goal):
            return False
        if s == goal:
            return len(set(s)) < len(s)  # the swap must change nothing: two equal letters are needed
        diff = [(a, b) for a, b in zip(s, goal) if a != b]
        # exactly two mismatches, and swapping them makes both positions right
        return len(diff) == 2 and diff[0] == diff[1][::-1]

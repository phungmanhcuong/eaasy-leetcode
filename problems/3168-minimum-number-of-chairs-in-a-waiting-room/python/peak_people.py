class Solution:
    def minimumChairs(self, s: str) -> int:
        inside = most = 0
        for c in s:
            inside += 1 if c == "E" else -1
            most = max(most, inside)  # the busiest moment
        return most

class Solution:
    def secondsToRemoveOccurrences(self, s: str) -> int:
        zeros = time = 0  # time: when the latest 1 reaches its final place
        for c in s:
            if c == "0":
                zeros += 1
            elif zeros:
                time = max(time + 1, zeros)  # it needs `zeros` moves, and waits for the 1 ahead
        return time

class Solution:
    def minSwaps(self, s: str) -> int:
        open_ = unmatched = 0  # '[' still waiting; ']' with nothing to close
        for c in s:
            if c == "[":
                open_ += 1
            elif open_:
                open_ -= 1
            else:
                unmatched += 1
        return (unmatched + 1) // 2  # one swap fixes two unmatched ']'

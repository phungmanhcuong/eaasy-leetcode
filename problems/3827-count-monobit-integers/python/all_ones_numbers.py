class Solution:
    def countMonobit(self, n: int) -> int:
        count, v = 1, 1  # 0 is all zeros
        while v <= n:
            count += 1  # 1, 3, 7, 15, ...: all ones
            v = v * 2 + 1
        return count

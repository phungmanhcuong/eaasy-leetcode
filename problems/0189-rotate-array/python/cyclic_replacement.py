class Solution:
    def rotate(self, nums: List[int], k: int) -> None:
        n = len(nums)
        k %= n
        moved = 0
        start = 0
        while moved < n:
            # follow one cycle: start -> start + k -> start + 2k -> ... back to start
            pos = start
            carried = nums[start]
            while True:
                nxt = (pos + k) % n
                nums[nxt], carried = carried, nums[nxt]
                pos = nxt
                moved += 1
                if pos == start:
                    break
            start += 1

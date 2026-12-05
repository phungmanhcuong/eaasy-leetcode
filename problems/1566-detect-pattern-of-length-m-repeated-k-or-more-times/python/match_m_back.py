class Solution:
    def containsPattern(self, arr: List[int], m: int, k: int) -> bool:
        run = 0  # positions in a row that equal the value m steps earlier
        for i in range(m, len(arr)):
            run = run + 1 if arr[i] == arr[i - m] else 0
            if run == (k - 1) * m:
                return True  # the block before them, plus k - 1 exact copies
        return False

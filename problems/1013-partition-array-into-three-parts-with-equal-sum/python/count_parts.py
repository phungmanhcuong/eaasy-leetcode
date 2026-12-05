class Solution:
    def canThreePartsEqualSum(self, arr: List[int]) -> bool:
        total = sum(arr)
        if total % 3:
            return False
        target = total // 3
        parts = running = 0
        for x in arr:
            running += x
            if running == target:
                parts += 1  # close a part as early as possible
                running = 0
        return parts >= 3  # extra parts (possible only when the target is 0) can be merged

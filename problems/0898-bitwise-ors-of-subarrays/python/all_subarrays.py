class Solution:
    def subarrayBitwiseORs(self, arr: List[int]) -> int:
        seen = set()
        for start in range(len(arr)):
            value = 0
            for end in range(start, len(arr)):
                value |= arr[end]
                seen.add(value)
        return len(seen)

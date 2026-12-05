class Solution:
    def intersection(self, nums: List[List[int]]) -> List[int]:
        count = Counter(x for arr in nums for x in arr)  # values are distinct inside one array
        return sorted(x for x, c in count.items() if c == len(nums))

class Solution:
    def mostFrequent(self, nums: List[int], key: int) -> int:
        count = Counter(b for a, b in zip(nums, nums[1:]) if a == key)  # the numbers right after the key
        return count.most_common(1)[0][0]

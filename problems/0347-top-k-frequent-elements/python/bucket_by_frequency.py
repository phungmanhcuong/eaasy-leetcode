class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = Counter(nums)
        # bucket[f]: the values that occur exactly f times; a frequency is at most n
        bucket = [[] for _ in range(len(nums) + 1)]
        for value, f in count.items():
            bucket[f].append(value)
        res = []
        for f in range(len(nums), 0, -1):  # from the highest frequency down
            res.extend(bucket[f])
            if len(res) >= k:
                break
        return res[:k]

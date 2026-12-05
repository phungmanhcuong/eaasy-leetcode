class Solution:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        seen, res = set(), []
        for x in nums:
            if x in seen:
                res.append(x)  # already seen: this one appears twice
            seen.add(x)
        return res

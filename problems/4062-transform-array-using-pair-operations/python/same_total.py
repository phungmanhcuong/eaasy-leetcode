class Solution:
    def canTransform(self, source: List[int], target: List[int]) -> bool:
        return sum(source) == sum(target)  # the total never changes, and anything with the same total can be reached

class Solution:
    def numberOfArrays(self, differences: List[int], lower: int, upper: int) -> int:
        prefix = list(accumulate(differences, initial=0))  # the sequence when it starts at 0
        return max(0, (upper - lower) - (max(prefix) - min(prefix)) + 1)  # how far the shape can slide

class Solution:
    def occurrencesOfElement(self, nums: List[int], queries: List[int], x: int) -> List[int]:
        pos = [i for i, v in enumerate(nums) if v == x]  # where x appears, in order
        return [pos[q - 1] if q <= len(pos) else -1 for q in queries]  # the q-th copy (1-based)

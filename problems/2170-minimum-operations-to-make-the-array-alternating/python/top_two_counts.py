class Solution:
    def minimumOperations(self, nums: List[int]) -> int:
        def top_two(group: List[int]) -> List[tuple]:
            best = Counter(group).most_common(2)
            return best + [(0, 0)] * (2 - len(best))  # value 0 never appears, so it works as "none"

        (e1, ce1), (_, ce2) = top_two(nums[0::2])
        (o1, co1), (_, co2) = top_two(nums[1::2])
        if e1 != o1:
            keep = ce1 + co1  # both keep their most common value
        else:
            keep = max(ce1 + co2, ce2 + co1)  # one group must use its second choice
        return len(nums) - keep

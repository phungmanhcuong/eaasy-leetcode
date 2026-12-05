class Solution:
    def sortJumbled(self, mapping: List[int], nums: List[int]) -> List[int]:
        def mapped(x: int) -> int:
            return int("".join(str(mapping[int(d)]) for d in str(x)))  # 0 still has one digit

        return sorted(nums, key=mapped)  # Python's sort keeps ties in their original order

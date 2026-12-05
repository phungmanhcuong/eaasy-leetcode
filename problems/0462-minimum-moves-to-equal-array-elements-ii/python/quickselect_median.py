class Solution:
    def minMoves2(self, nums: List[int]) -> int:
        def select(items: List[int], k: int) -> int:
            """The k-th smallest element (0-based), by quickselect."""
            while True:
                pivot = random.choice(items)
                smaller = [x for x in items if x < pivot]
                equal = sum(1 for x in items if x == pivot)
                if k < len(smaller):
                    items = smaller
                elif k < len(smaller) + equal:
                    return pivot  # k falls in the block of elements equal to the pivot
                else:
                    k -= len(smaller) + equal
                    items = [x for x in items if x > pivot]

        median = select(nums, len(nums) // 2)
        return sum(abs(x - median) for x in nums)

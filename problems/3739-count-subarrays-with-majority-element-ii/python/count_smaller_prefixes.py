class Solution:
    def countMajoritySubarrays(self, nums: List[int], target: int) -> int:
        n = len(nums)
        size = 2 * n + 2
        tree = [0] * (size + 1)

        def add(i: int) -> None:
            while i <= size:
                tree[i] += 1
                i += i & -i

        def query(i: int) -> int:
            s = 0
            while i > 0:
                s += tree[i]
                i -= i & -i
            return s

        prefix = n + 1  # shifted so it stays positive (prefix sums range from -n to n)
        add(prefix)
        count = 0
        for x in nums:
            prefix += 1 if x == target else -1
            count += query(prefix - 1)  # earlier prefixes that are smaller: positive score
            add(prefix)
        return count

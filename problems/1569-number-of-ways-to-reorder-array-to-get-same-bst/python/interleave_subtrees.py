class Solution:
    def numOfWays(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        result = 1
        stack = [nums]  # each list: the order in which one subtree's numbers arrive
        while stack:  # no recursion: a sorted input would make it 1000 levels deep
            seq = stack.pop()
            if len(seq) <= 2:
                continue  # only one shape-preserving order
            root = seq[0]
            left = [x for x in seq[1:] if x < root]  # keeps each side's own order
            right = [x for x in seq[1:] if x > root]
            result = result * comb(len(seq) - 1, len(left)) % mod  # where the left numbers go among the others
            stack += [left, right]
        return (result - 1) % mod  # leave out the original order itself

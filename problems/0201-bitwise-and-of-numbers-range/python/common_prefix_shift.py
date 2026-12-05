class Solution:
    def rangeBitwiseAnd(self, left: int, right: int) -> int:
        shift = 0
        while left != right:  # drop low bits until only the common leading bits are left
            left >>= 1
            right >>= 1
            shift += 1
        return left << shift  # the common prefix, with zeros below it

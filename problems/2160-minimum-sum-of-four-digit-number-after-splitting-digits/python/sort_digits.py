class Solution:
    def minimumSum(self, num: int) -> int:
        a, b, c, d = sorted(int(x) for x in str(num))
        return (10 * a + c) + (10 * b + d)  # the small digits take the tens places
